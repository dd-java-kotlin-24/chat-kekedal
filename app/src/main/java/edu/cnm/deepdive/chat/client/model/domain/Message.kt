package edu.cnm.deepdive.chat.client.model.domain

import com.squareup.moshi.JsonClass
import java.time.Instant

@JsonClass(generateAdapter = true)
data class Message(
    var sender: String,
    var content: String,
    var stored: Instant,
)
