package com.example.soccerfriends.util

import com.example.soccerfriends.model.domain.Match
import com.example.soccerfriends.model.domain.Team
import com.example.soccerfriends.model.remote.MatchRemote

fun MatchRemote.toDomainMatch(): Match {
    return Match(
        local = Team(
            name = this.local.nombre,
            flagUrl = this.local.bandera
        ),
        visitor = Team(
            name = this.visitante.nombre,
            flagUrl = this.visitante.bandera
        ),
        dateTimeText = "📅 $fecha · 🕒 $kickoffHoraEspana · Hora peninsular"
    )
}