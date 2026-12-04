package edu.cnm.deepdive.chat.client.service.auth

import java.net.URL

interface TokenParser {

    fun extractSubject(token: String): String

    fun isExpired(token: String): Boolean

    fun extractName(token: String): String

    fun extractAvatarUrl(token: String): URL?

}