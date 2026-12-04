package edu.cnm.deepdive.chat.client.service.proxy

import edu.cnm.deepdive.chat.client.model.domain.Channel
import retrofit2.http.GET
import retrofit2.http.Header

interface ChatApi {

    // TODO: Add abstract functions for communicating with Chat web service.
    @GET("chat/channels")
    suspend fun getChannels(@Header("Authorization") bearerToken: String): List<Channel>
}