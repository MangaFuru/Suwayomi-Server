/*
 * Adapted from keiyoushi/extensions-source at
 * df27a074c3eedbfb094ea5c332980640f6e02222.
 * Licensed under the Apache License, Version 2.0.
 */
package eu.kanade.tachiyomi.extension.all.komga

import androidx.preference.EditTextPreference
import androidx.preference.PreferenceScreen
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import java.time.format.DateTimeParseException

/** A release date has no time; every other Komga date is an instant. */
fun parseDate(date: String): Long = try {
    if ('T' in date) {
        Instant.parse(date).toEpochMilli()
    } else {
        LocalDate.parse(date).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
    }
} catch (_: DateTimeParseException) {
    0L
}

fun PreferenceScreen.addEditTextPreference(
    title: String,
    default: String,
    summary: String,
    dialogMessage: String? = null,
    validate: ((String) -> Boolean)? = null,
    validationMessage: String? = null,
    key: String = title,
    restartRequired: Boolean = false,
) {
    EditTextPreference(context).apply {
        this.key = key
        this.title = title
        this.summary = summary
        this.setDefaultValue(default)
        dialogTitle = title
        this.dialogMessage = dialogMessage

        setOnPreferenceChangeListener { _, newValue ->
            try {
                val text = newValue as String
                val result = text.isBlank() || validate?.invoke(text) ?: true
                result
            } catch (e: Exception) {
                e.printStackTrace()
                false
            }
        }
    }.also(::addPreference)
}
