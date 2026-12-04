/*
 * Adapted from keiyoushi/extensions-source at
 * df27a074c3eedbfb094ea5c332980640f6e02222.
 * Licensed under the Apache License, Version 2.0.
 */
package eu.kanade.tachiyomi.extension.all.komga.dto

import kotlinx.serialization.Serializable

@Serializable
class PageWrapperDto<T>(
    val content: List<T>,
    val empty: Boolean,
    val first: Boolean,
    val last: Boolean,
    val number: Long,
    val numberOfElements: Long,
    val size: Long,
    val totalElements: Long,
    val totalPages: Long,
)
