package com.studywithlove.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AiTutorEndpointPolicyTest {
    @Test
    fun normalizeTrimsWhitespace() {
        assertEquals("https://example.workers.dev/chat", AiTutorEndpointPolicy.normalize("  https://example.workers.dev/chat  "))
    }

    @Test
    fun emptyEndpointCanClearCustomValue() {
        assertTrue(AiTutorEndpointPolicy.isValid(""))
        assertTrue(AiTutorEndpointPolicy.isValid("   "))
    }

    @Test
    fun acceptsHttpsEndpointEndingInChat() {
        assertTrue(AiTutorEndpointPolicy.isValid("https://example.workers.dev/chat"))
    }

    @Test
    fun rejectsHttpEndpoint() {
        assertFalse(AiTutorEndpointPolicy.isValid("http://example.workers.dev/chat"))
    }

    @Test
    fun rejectsEndpointWithoutChatSuffix() {
        assertFalse(AiTutorEndpointPolicy.isValid("https://example.workers.dev"))
    }
}
