package com.example.soccerfriends.ui.bet

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.soccerfriends.R
import com.example.soccerfriends.data.remote.RetrofitClient
import com.example.soccerfriends.model.domain.Match
import com.example.soccerfriends.model.domain.Team
import com.example.soccerfriends.util.toDomainMatch
import kotlinx.coroutines.launch

class BetFragment : Fragment(R.layout.fragment_bet) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerMatches)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        lifecycleScope.launch {
            try {
                val jornadaRemote = RetrofitClient.api.getJornada1()

                Log.d("DEBUG", "Jornada recibida: ${jornadaRemote.nombre}")
                Log.d("DEBUG", "Partidos: ${jornadaRemote.partidos.size}")

                val matches = jornadaRemote.partidos.map {
                    it.toDomainMatch()
                }

                recyclerView.adapter = BetAdapter(matches)

            } catch (e: Exception) {
                Log.e("DEBUG", "Error cargando jornada", e)
            }
        }

        /*
        lifecycleScope.launch {
            try {
                val jornadaRemote = RetrofitClient.api.getJornada1()

                val matches = jornadaRemote.partidos.map {
                    it.toDomainMatch()
                }

                recyclerView.adapter = BetAdapter(matches)

            } catch (e: Exception) {
                e.printStackTrace()
            }

        }


        // Partido
        val fakeMatch = Match(
            local = Team(
                name = "España",
                flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/esp.png"
            ),
            visitor = Team(
                name = "Brasil",
                flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/bra.png"
            ),
            timeText = "🕒 18:00 · Hora peninsular"
        )

        // Lista de Partidos
        val matches = listOf(
            fakeMatch,
            Match(
            local = Team(
                name = "Francia",
                flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/fra.png"
            ),
            visitor = Team(
                name = "Alemania",
                flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/ger.png"
            ),
            timeText = "🕒 18:00 · Hora peninsular"
            ),
            Match(
                local = Team(
                    name = "México",
                    flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/mex.png"
                ),
                visitor = Team(
                    name = "EEUU",
                    flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/usa.png"
                ),
                timeText = "🕒 18:00 · Hora peninsular"
            ),
            Match(
                local = Team(
                    name = "Marruecos",
                    flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/mar.png"
                ),
                visitor = Team(
                    name = "Ghana",
                    flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/gha.png"
                ),
                timeText = "🕒 18:00 · Hora peninsular"
            ),
            Match(
                local = Team(
                    name = "Inglaterra",
                    flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/eng.png"
                ),
                visitor = Team(
                    name = "Cabo Verde",
                    flagUrl = "https://raw.githubusercontent.com/ObidioTimoteo/soccer-friends/main/images/flags/ksa.png"
                ),
                timeText = "🕒 18:00 · Hora peninsular"
            )
        )

        */

        // recyclerView.adapter = BetAdapter(matches)

    }
}