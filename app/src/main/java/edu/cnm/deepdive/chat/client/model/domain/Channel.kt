package edu.cnm.deepdive.chat.client.model.domain

import com.squareup.moshi.JsonClass
import java.time.Instant
import java.util.UUID

@JsonClass(generateAdapter = true)
data class Channel(
    val key: UUID,
    val name: String,
    val description: String? = null,
    val created: Instant,
)
