package com.studywithlove.app.presentation.home

/**
 * Minimal topic data required to calculate the home dashboard.
 * This model deliberately contains no Android or persistence dependencies.
 */
data class HomeTopicProgress(
    val chapter: String,
    val topic: String,
    val includedInExamScope: Boolean,
    val progressPercent: Int
)

/** Values consumed by the home screen for its progress summary and resume action. */
data class HomeDashboardSummary(
    val totalTopics: Int,
    val completedTopics: Int,
    val overallPercent: Int,
    val resumeChapter: String?,
    val resumeTopic: String?
) {
    val hasResumeTopic: Boolean
        get() = !resumeChapter.isNullOrEmpty() && !resumeTopic.isNullOrEmpty()
}

/**
 * Pure home-dashboard calculations extracted from MainActivity.
 *
 * Resume priority matches the legacy behavior:
 * 1. Keep the previously opened topic when it still exists.
 * 2. Otherwise choose the first unfinished topic in the active exam scope.
 * 3. If all scoped topics are complete, fall back to the first available topic.
 */
object HomeDashboardCalculator {
    @JvmStatic
    fun calculate(
        topics: List<HomeTopicProgress>,
        preferredChapter: String?,
        preferredTopic: String?
    ): HomeDashboardSummary {
        val scopedTopics = topics.filter { it.includedInExamScope }
        val completed = scopedTopics.count { it.progressPercent.coerceIn(0, 100) == 100 }
        val total = scopedTopics.size

        val preferred = topics.firstOrNull {
            !preferredChapter.isNullOrEmpty() &&
                !preferredTopic.isNullOrEmpty() &&
                it.chapter == preferredChapter &&
                it.topic == preferredTopic
        }
        val nextUnfinished = topics.firstOrNull {
            it.includedInExamScope && it.progressPercent.coerceIn(0, 100) < 100
        }
        val fallback = topics.firstOrNull()
        val resume = preferred ?: nextUnfinished ?: fallback

        return HomeDashboardSummary(
            totalTopics = total,
            completedTopics = completed,
            overallPercent = if (total == 0) 0 else completed * 100 / total,
            resumeChapter = resume?.chapter,
            resumeTopic = resume?.topic
        )
    }
}
