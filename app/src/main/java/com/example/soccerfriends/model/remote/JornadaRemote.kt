package com.example.soccerfriends.model.remote

data class JornadaRemote (
    val jornadaId : Int,
    val nombre: String,
    val fase: String,
    val partidos: List<MatchRemote>
)