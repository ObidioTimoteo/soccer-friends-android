package com.example.soccerfriends.data.remote

import com.example.soccerfriends.model.remote.JornadaRemote
import retrofit2.http.GET

interface ApiService {
    @GET("jornadas/jornada.json")
    suspend fun getJornada1(): JornadaRemote
}