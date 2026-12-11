package com.livetelly.tv.feature.marmot.iptv

import java.io.BufferedInputStream
import java.io.ByteArrayOutputStream
import java.net.Inet4Address
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
import java.nio.charset.StandardCharsets
import java.util.concurrent.atomic.AtomicBoolean

/**
 * 轻量级局域网扫码传源 HTTP 服务（v1.2.0）。
 * 手机与电视处于同一 Wi-Fi / 局域网时，扫码即可推送 M3U 订阅链接、上传本地 .m3u/.txt 文件或一键恢复内置源。
 */
class LanM3uServer(
    private val preferredPort: Int = 8989,
    private val onUrlSubmitted: (String) -> Unit,
    private val onM3uContentSubmitted: (String) -> Unit,
    private val onResetRequested: () -> Unit
) {
    private val running = AtomicBoolean(false)
    private var serverSocket: ServerSocket? = null
    private var acceptThread: Thread? = null

    val actualPort: Int
        get() = serverSocket?.localPort ?: -1

    fun start(): Int {
        if (running.get()) return actualPort
        val ss = runCatching { ServerSocket(preferredPort) }
            .getOrElse { ServerSocket(0) }
        serverSocket = ss
        running.set(true)
        acceptThread = Thread({
            while (running.get()) {
                val client = runCatching { ss.accept() }.getOrNull() ?: break
                Thread { handleClient(client) }.start()
            }
        }, "LanM3uServer-Accept").apply {
            isDaemon = true
            start()
        }
        return ss.localPort
    }

    fun stop() {
        running.set(false)
        runCatching { serverSocket?.close() }
        serverSocket = null
        acceptThread = null
    }

    private fun handleClient(socket: Socket) {
        socket.use { s ->
            runCatching {
                s.soTimeout = 8000
                val input = BufferedInputStream(s.getInputStream())
                val headerBytes = ByteArrayOutputStream()
                var matched = 0
                val delimiter = byteArrayOf('\r'.code.toByte(), '\n'.code.toByte(), '\r'.code.toByte(), '\n'.code.toByte())
                while (headerBytes.size() < 32 * 1024) {
                    val b = input.read()
                    if (b == -1) break
                    headerBytes.write(b)
                    if (b.toByte() == delimiter[matched]) {
                        matched++
                        if (matched == 4) break
                    } else {
                        matched = if (b.toByte() == delimiter[0]) 1 else 0
                    }
                }
                val headerText = headerBytes.toString(StandardCharsets.UTF_8.name())
                val lines = headerText.split("\r\n")
                val requestLine = lines.firstOrNull().orEmpty().split(" ")
                if (requestLine.size < 2) return
                val method = requestLine[0].uppercase()
                val path = requestLine[1].substringBefore("?")

                var contentLength = 0
                for (line in lines.drop(1)) {
                    if (line.startsWith("Content-Length:", ignoreCase = true)) {
                        contentLength = line.substringAfter(":").trim().toIntOrNull() ?: 0
                    }
                }
                val bodyBytes = if (contentLength > 0 && contentLength <= 8 * 1024 * 1024) {
                    val buf = ByteArray(contentLength)
                    var read = 0
                    while (read < contentLength) {
                        val n = input.read(buf, read, contentLength - read)
                        if (n <= 0) break
                        read += n
                    }
                    String(buf, 0, read, StandardCharsets.UTF_8)
                } else ""

                val out = s.getOutputStream()
                when {
                    method == "GET" && (path == "/" || path == "/index.html") -> {
                        writeResponse(out, 200, "text/html; charset=utf-8", UPLOAD_PAGE_HTML)
                    }
                    method == "POST" && path == "/api/url" -> {
                        val url = bodyBytes.trim()
                        if (url.startsWith("http://", ignoreCase = true) || url.startsWith("https://", ignoreCase = true)) {
                            onUrlSubmitted(url)
                            writeResponse(out, 200, "application/json; charset=utf-8", """{"ok":true,"msg":"订阅链接已推送至电视，正在刷新频道..."}""")
                        } else {
                            writeResponse(out, 400, "application/json; charset=utf-8", """{"ok":false,"msg":"请输入以 http:// 或 https:// 开头的有效订阅地址"}""")
                        }
                    }
                    method == "POST" && path == "/api/m3u" -> {
                        val raw = bodyBytes.trim()
                        if (raw.contains("#EXTINF", ignoreCase = true) || raw.contains("http://", ignoreCase = true) || raw.contains("https://", ignoreCase = true)) {
                            onM3uContentSubmitted(raw)
                            writeResponse(out, 200, "application/json; charset=utf-8", """{"ok":true,"msg":"M3U 节目单已接收，电视端正在刷新..."}""")
                        } else {
                            writeResponse(out, 400, "application/json; charset=utf-8", """{"ok":false,"msg":"未识别到有效的 M3U 频道内容"}""")
                        }
                    }
                    method == "POST" && path == "/api/reset" -> {
                        onResetRequested()
                        writeResponse(out, 200, "application/json; charset=utf-8", """{"ok":true,"msg":"已恢复内置精选直播源"}""")
                    }
                    else -> {
                        writeResponse(out, 404, "text/plain; charset=utf-8", "Not Found")
                    }
                }
                out.flush()
            }
        }
    }

    private fun writeResponse(out: java.io.OutputStream, code: Int, contentType: String, body: String) {
        val bytes = body.toByteArray(StandardCharsets.UTF_8)
        val statusText = when (code) {
            200 -> "OK"
            400 -> "Bad Request"
            else -> "Not Found"
        }
        val header = "HTTP/1.1 $code $statusText\r\n" +
            "Content-Type: $contentType\r\n" +
            "Content-Length: ${bytes.size}\r\n" +
            "Connection: close\r\n\r\n"
        out.write(header.toByteArray(StandardCharsets.US_ASCII))
        out.write(bytes)
    }

    companion object {
        /** 获取电视当前局域网 IPv4 地址（优先 Wi-Fi/以太网，排除回环地址）。 */
        fun findLanIpv4(): String {
            return runCatching {
                val interfaces = NetworkInterface.getNetworkInterfaces() ?: return "127.0.0.1"
                var fallback = "127.0.0.1"
                for (ni in interfaces) {
                    if (!ni.isUp || ni.isLoopback) continue
                    for (addr in ni.inetAddresses) {
                        if (addr is Inet4Address && !addr.isLoopbackAddress) {
                            val ip = addr.hostAddress ?: continue
                            if (ip.startsWith("192.168.") || ip.startsWith("10.") || ip.startsWith("172.")) {
                                return ip
                            }
                            fallback = ip
                        }
                    }
                }
                fallback
            }.getOrDefault("127.0.0.1")
        }

        private const val UPLOAD_PAGE_HTML = """<!DOCTYPE html>
<html lang="zh-CN">
<head>
<meta charset="utf-8"/>
<meta name="viewport" content="width=device-width,initial-scale=1"/>
<title>视界频道 · 局域网传源</title>
<style>
*{box-sizing:border-box}
body{margin:0;padding:20px;background:#080C14;color:#F8FAFC;font-family:-apple-system,BlinkMacSystemFont,sans-serif}
.card{max-width:480px;margin:0 auto 16px;background:#111827;border:1px solid #1E293B;border-radius:16px;padding:20px}
h1{font-size:20px;margin:0 0 6px;color:#38BDF8}
p{margin:0 0 14px;color:#94A3B8;font-size:13px;line-height:1.5}
input[type=text],textarea{width:100%;background:#0B1120;border:1px solid #334155;border-radius:10px;padding:12px;color:#fff;font-size:14px;margin-bottom:12px}
input[type=file]{width:100%;margin-bottom:12px;color:#CBD5E1}
button{width:100%;padding:12px;border:0;border-radius:10px;background:#0EA5E9;color:#fff;font-size:15px;font-weight:600;cursor:pointer}
button.sec{background:#1E293B;color:#CBD5E1;margin-top:8px}
#status{margin-top:12px;font-size:13px;color:#38BDF8;min-height:18px;text-align:center}
</style>
</head>
<body>
<div class="card">
  <h1>视界频道 · 局域网传源</h1>
  <p>推送自定义 M3U 订阅链接，或直接从手机上传本地 .m3u / .m3u8 播放列表到电视。</p>
  <input id="url" type="text" placeholder="https://example.com/playlist.m3u"/>
  <button onclick="sendUrl()">推送订阅链接到电视</button>
</div>
<div class="card">
  <h1 style="font-size:16px">上传本地 M3U 文件</h1>
  <input id="file" type="file" accept=".m3u,.m3u8,.txt"/>
  <button onclick="sendFile()">上传文件并刷新电视</button>
  <button class="sec" onclick="resetSrc()">恢复内置精选源</button>
  <div id="status"></div>
</div>
<script>
const st = m => document.getElementById('status').textContent = m;
async function sendUrl(){
  const u = document.getElementById('url').value.trim();
  if(!u){ st('请先输入订阅链接'); return; }
  st('正在推送...');
  const r = await fetch('/api/url',{method:'POST',body:u});
  const j = await r.json(); st(j.msg);
}
async function sendFile(){
  const f = document.getElementById('file').files[0];
  if(!f){ st('请先选择 .m3u / .m3u8 文件'); return; }
  st('正在读取并上传...');
  const text = await f.text();
  const r = await fetch('/api/m3u',{method:'POST',body:text});
  const j = await r.json(); st(j.msg);
}
async function resetSrc(){
  st('正在恢复默认源...');
  const r = await fetch('/api/reset',{method:'POST'});
  const j = await r.json(); st(j.msg);
}
</script>
</body>
</html>"""
    }
}
