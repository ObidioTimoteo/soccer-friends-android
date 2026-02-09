package com.example.soccerfriends.model.remote

data class MatchRemote (
    val local: TeamRemote,
    val visitante: TeamRemote,
    val kickoffUtc: String
)