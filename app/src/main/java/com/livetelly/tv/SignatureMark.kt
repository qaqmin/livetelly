// LiveTelly (视界频道) - Copyright (C) 2026 qaqmin <https://github.com/qaqmin/livetelly>
package com.livetelly.tv

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import java.security.MessageDigest
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * 代码级原创归属与防盗校验模块（参考 TiebaLite SignatureMark 架构）。
 *
 * Maintainer: qaqmin (min09577)
 * Official Repository: https://github.com/qaqmin/livetelly
 * Codeberg Mirror: https://codeberg.org/min09577/livetelly
 */
object SignatureMark {
    const val AUTHOR = "qaqmin"
    const val AUTHOR_DISPLAY = "qaqmin (min09577)"
    const val REPO_URL = "https://github.com/qaqmin/livetelly"
    const val MIRROR_URL = "https://codeberg.org/min09577/livetelly"
    const val PROFILE_URL = "https://github.com/qaqmin"
    const val EXPECTED_PACKAGE = "com.livetelly.tv"
    const val FINGERPRINT = "LT::qaqmin::tv-1.x"

    private val K1 = byteArrayOf(0x71.toByte(), 0x61.toByte(), 0x71.toByte(), 0x6D.toByte(), 0x69.toByte(), 0x6E.toByte(), 0x21.toByte(), 0x23.toByte())
    private val K2 = byteArrayOf(0x4C.toByte(), 0x69.toByte(), 0x76.toByte(), 0x65.toByte(), 0x54.toByte(), 0x76.toByte(), 0x32.toByte(), 0x36.toByte())
    private val S1 = byteArrayOf(0x99.toByte(), 0x40.toByte(), 0x0D.toByte(), 0x98.toByte(), 0xCB.toByte(), 0x06.toByte(), 0x06.toByte(), 0x30.toByte(), 0x36.toByte(), 0xFA.toByte(), 0xAC.toByte(), 0x5C.toByte(), 0x19.toByte(), 0xF4.toByte(), 0x4C.toByte(), 0x7B.toByte())
    private val S2 = byteArrayOf(0xB9.toByte(), 0x20.toByte(), 0x32.toByte(), 0xBB.toByte(), 0x42.toByte(), 0xF8.toByte(), 0xFA.toByte(), 0x12.toByte(), 0xC9.toByte(), 0x56.toByte(), 0x0E.toByte(), 0x39.toByte(), 0x76.toByte(), 0x25.toByte(), 0x6A.toByte(), 0x41.toByte(), 0xDD.toByte(), 0xF7.toByte(), 0xDD.toByte(), 0x0F.toByte(), 0xD5.toByte(), 0xA0.toByte(), 0x16.toByte(), 0x23.toByte(), 0x6C.toByte(), 0x96.toByte())
    private val C1 = byteArrayOf(0x41.toByte(), 0xE3.toByte(), 0x08.toByte(), 0xDD.toByte(), 0x94.toByte(), 0x60.toByte(), 0xF6.toByte(), 0x0F.toByte(), 0xD3.toByte(), 0x88.toByte(), 0x9A.toByte(), 0x70.toByte(), 0x3B.toByte(), 0x2D.toByte(), 0x08.toByte(), 0xA0.toByte(), 0x2D.toByte(), 0x6F.toByte(), 0x37.toByte(), 0x70.toByte(), 0x02.toByte(), 0xF8.toByte(), 0x68.toByte(), 0xF0.toByte(), 0x66.toByte(), 0x56.toByte(), 0x79.toByte(), 0xF3.toByte(), 0x9F.toByte(), 0xF7.toByte(), 0xE2.toByte(), 0x83.toByte(), 0x63.toByte(), 0x3C.toByte(), 0x75.toByte(), 0x5F.toByte(), 0xDE.toByte(), 0x71.toByte(), 0xCE.toByte(), 0x8C.toByte(), 0x28.toByte(), 0xBB.toByte(), 0xA7.toByte(), 0xE5.toByte(), 0xF9.toByte(), 0x7A.toByte(), 0x86.toByte(), 0xB1.toByte(), 0x27.toByte(), 0x37.toByte(), 0x60.toByte(), 0xF1.toByte(), 0x35.toByte(), 0xAA.toByte(), 0x48.toByte(), 0xEE.toByte(), 0x72.toByte(), 0xF5.toByte(), 0x3C.toByte(), 0x86.toByte(), 0xB3.toByte(), 0x57.toByte(), 0xFA.toByte(), 0x46.toByte())

    private fun key(): SecretKeySpec {
        val full = ByteArray(16)
        K1.copyInto(full, 0)
        K2.copyInto(full, 8)
        return SecretKeySpec(full, "AES")
    }

    private fun dec(data: ByteArray, ivSeed: Byte): String = try {
        val cipher = Cipher.getInstance("AES/CTR/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, key(), IvParameterSpec(ByteArray(16) { ivSeed }))
        String(cipher.doFinal(data), Charsets.UTF_8).trim('\u0000')
    } catch (_: Exception) { "" }

    /** 解密还原受保护的作者与官方仓库水印。 */
    fun mark(): String = dec(S1, 0x11) + dec(S2, 0x22)

    /** 解密还原官方正式版签名证书 SHA-256 指纹。 */
    fun expectedCertSha256(): String = dec(C1, 0x33)

    /** 校验静态水印与常量是否被篡改。 */
    fun verify(): Boolean = mark() == "$AUTHOR|$REPO_URL"

    /**
     * 运行时完整防盗校验：
     * 1. 静态 AES-CTR 水印校验
     * 2. 包名防改包校验
     * 3. 正式版签名证书 SHA-256 校验（Debug 构建跳过证书比对）
     */
    @Suppress("DEPRECATION")
    fun verifyRuntimeIntegrity(context: Context): Boolean {
        if (!verify()) return false
        if (context.packageName != EXPECTED_PACKAGE) return false
        if (BuildConfig.DEBUG) return true
        val actual = readSigningCertSha256(context) ?: return false
        return actual.equals(expectedCertSha256(), ignoreCase = true)
    }

    @Suppress("DEPRECATION")
    fun readSigningCertSha256(context: Context): String? {
        return runCatching {
            val pm = context.packageManager
            val sigBytes = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                val info = pm.getPackageInfo(context.packageName, PackageManager.GET_SIGNING_CERTIFICATES)
                val signers = info.signingInfo?.apkContentsSigners
                    ?: info.signingInfo?.signingCertificateHistory
                signers?.firstOrNull()?.toByteArray()
            } else {
                val info = pm.getPackageInfo(context.packageName, PackageManager.GET_SIGNATURES)
                info.signatures?.firstOrNull()?.toByteArray()
            } ?: return@runCatching null
            val digest = MessageDigest.getInstance("SHA-256").digest(sigBytes)
            digest.joinToString("") { "%02x".format(it) }
        }.getOrNull()
    }
}
