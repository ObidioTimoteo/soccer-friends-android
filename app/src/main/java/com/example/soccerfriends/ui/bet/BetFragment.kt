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

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: BetAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Inicializamos el RecyclerView
        recyclerView = view.findViewById(R.id.recyclerMatches)

        // 2. Creamos el adapter vacío
        adapter = BetAdapter(emptyList())

        // 3. Configuramos el RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        // 4. Cargamos los datos
        loadJornada()

    }

    private fun loadJornada() {
        lifecycleScope.launch {
            try {
                val jornadaRemote = RetrofitClient.api.getJornada1()

                val matches = jornadaRemote.partidos.map {
                    it.toDomainMatch()
                }

                adapter.updateMatches(matches)

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}