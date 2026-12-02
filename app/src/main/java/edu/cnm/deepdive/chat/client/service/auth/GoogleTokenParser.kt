package edu.cnm.deepdive.chat.client.service.auth

import android.util.Base64
import jakarta.inject.Inject
import org.json.JSONObject

class GoogleTokenParser @Inject constructor() : TokenParser {
    override fun extractSubject(token: String): String {
        return extract(token).getString("sub")
    }

    override fun isExpired(token: String): Boolean {
        return try {
            val expiration = extract(token).getLong("exp")
            expiration < System.currentTimeMillis() / 1000 + 300
        } catch (e: Exception) {
            true
        }
    }

    override fun extractName(token: String): String {
        return extract(token).getString("name")
    }

    private fun extract(token: String): JSONObject {
        val payload = token.split(".")[1]
        val decodedPayload = String(Base64.decode(payload, Base64.URL_SAFE or Base64.NO_WRAP))
        return JSONObject(decodedPayload)
    }
}