package edu.cnm.deepdive.chat.client.model.domain

import java.net.URL

data class User(
    val key: String? = null,
    val displayName: String,
    val avatar: URL? = null
)