package com.example.soccerfriends.model.domain

data class Match (
    val local: Team,
    val visitor: Team,
    val dateTimeText: String
)