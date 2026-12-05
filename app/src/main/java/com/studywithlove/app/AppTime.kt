package com.studywithlove.app

import java.util.TimeZone

/**
 * Provides the device's current time zone consistently across the app.
 * @JvmStatic preserves existing Java call sites during the migration.
 */
object AppTime {
    @JvmStatic
    fun zone(): TimeZone = TimeZone.getDefault()
}
