// LiveTelly (视界频道) - Copyright (C) 2026 qaqmin <https://github.com/qaqmin/livetelly>
package com.livetelly.tv

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SignatureMarkTest {

    @Test
    fun provenanceMarkAndCertSha256VerifyCleanly() {
        assertEquals("qaqmin", SignatureMark.AUTHOR)
        assertEquals("https://github.com/qaqmin/livetelly", SignatureMark.REPO_URL)
        assertEquals("https://codeberg.org/min09577/livetelly", SignatureMark.MIRROR_URL)
        assertEquals("qaqmin|https://github.com/qaqmin/livetelly", SignatureMark.mark())
        assertEquals("eada962c8d4b71b74c97e832065ecfedb9a6030a2bdb143682ef363fc8391018", SignatureMark.expectedCertSha256())
        assertTrue(SignatureMark.verify())
    }
}
