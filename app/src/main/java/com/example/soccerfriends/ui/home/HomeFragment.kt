package com.example.soccerfriends.ui.home

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.soccerfriends.R

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnApostar = view.findViewById<Button>(R.id.btnApostar)

        btnApostar.setOnClickListener {
            findNavController().navigate(R.id.betFragment)
        }
    }
}