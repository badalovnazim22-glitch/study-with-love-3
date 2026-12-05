package com.studywithlove.app

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class AiTutorChatHistoryStoreTest {
    @Test
    fun takeInterruptedQuestionRemovesLastUserMessage() {
        val history = mutableListOf(
            JSONObject().put("role", "model").put("content", "Earlier answer"),
            JSONObject().put("role", "user").put("content", "Unanswered question")
        )

        assertEquals("Unanswered question", AiTutorChatHistoryStore.takeInterruptedQuestion(history))
        assertEquals(1, history.size)
        assertEquals("model", history.last().optString("role"))
    }

    @Test
    fun takeInterruptedQuestionDoesNotRemoveCompletedConversation() {
        val history = mutableListOf(
            JSONObject().put("role", "user").put("content", "Question"),
            JSONObject().put("role", "model").put("content", "Answer")
        )

        assertNull(AiTutorChatHistoryStore.takeInterruptedQuestion(history))
        assertEquals(2, history.size)
    }

    @Test
    fun takeInterruptedQuestionReturnsNullForEmptyHistory() {
        assertNull(AiTutorChatHistoryStore.takeInterruptedQuestion(mutableListOf()))
    }
}
