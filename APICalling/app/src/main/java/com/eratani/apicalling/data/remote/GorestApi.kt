package com.eratani.apicalling.data.remote

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST

interface GorestApi {

    @GET("users")
    suspend fun getUsers(): List<UsersResponse>

    @POST("users")
    @Headers("Authorization: Bearer 36e444a3c3c14625c5c9edcacae65ac0016df535cc066c93b2893b957d4e8086")
    suspend fun postUsers(
        @Body request: UserRequest
    ): UsersResponse
}