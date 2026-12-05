package com.studywithlove.app

/**
 * Validation and normalization for the AI tutor endpoint preference.
 * Empty values remain valid so users can clear a custom endpoint.
 */
object AiTutorEndpointPolicy {
    private const val REQUIRED_SCHEME = "https://"
    private const val REQUIRED_PATH_SUFFIX = "/chat"

    @JvmStatic
    fun normalize(value: String?): String = value?.trim().orEmpty()

    @JvmStatic
    fun isValid(value: String?): Boolean {
        val endpoint = normalize(value)
        return endpoint.isEmpty() ||
            (endpoint.startsWith(REQUIRED_SCHEME) && endpoint.endsWith(REQUIRED_PATH_SUFFIX))
    }
}
