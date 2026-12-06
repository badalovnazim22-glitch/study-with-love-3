package com.studywithlove.app

import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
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
    @Test
    fun removeLastUserMessageRemovesMatchingQuestion() {
        val history = mutableListOf(
            JSONObject().put("role", "user").put("content", "Question")
        )

        assertEquals(true, AiTutorChatHistoryStore.removeLastUserMessage(history, "Question"))
        assertEquals(0, history.size)
    }

    @Test
    fun removeLastUserMessageKeepsDifferentQuestion() {
        val history = mutableListOf(
            JSONObject().put("role", "user").put("content", "Keep me")
        )

        assertEquals(false, AiTutorChatHistoryStore.removeLastUserMessage(history, "Other"))
        assertEquals(1, history.size)
    }

    @Test
    fun removeLastUserMessageDoesNotRemoveModelAnswer() {
        val history = mutableListOf(
            JSONObject().put("role", "model").put("content", "Answer")
        )

        assertEquals(false, AiTutorChatHistoryStore.removeLastUserMessage(history, null))
        assertEquals(1, history.size)
    }

    @Test
    fun appendMessageAddsUserAndModelMessages() {
        val history = mutableListOf<JSONObject>()

        assertEquals(true, AiTutorChatHistoryStore.appendMessage(history, "user", "Question"))
        assertEquals(true, AiTutorChatHistoryStore.appendMessage(history, "model", "Answer"))
        assertEquals(2, history.size)
        assertEquals("user", history[0].optString("role"))
        assertEquals("Question", history[0].optString("content"))
        assertEquals("model", history[1].optString("role"))
        assertEquals("Answer", history[1].optString("content"))
    }

    @Test
    fun appendMessageRejectsUnknownRole() {
        val history = mutableListOf<JSONObject>()

        assertEquals(false, AiTutorChatHistoryStore.appendMessage(history, "system", "Not allowed"))
        assertEquals(0, history.size)
    }

}