package com.example.soccerfriends.ui.bet

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.soccerfriends.R
import com.example.soccerfriends.model.domain.Match

class BetAdapter (
    private var matches: List<Match>
) : RecyclerView.Adapter<BetAdapter.MatchViewHolder>() {

    inner class MatchViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtLocal: TextView = view.findViewById(R.id.txtLocal)
        val txtVisitor: TextView = view.findViewById(R.id.txtVisitor)
        val imgLocal: ImageView = view.findViewById(R.id.imgLocal)
        val imgVisitor: ImageView = view.findViewById(R.id.imgVisitor)
        val txtMatchTime: TextView = view.findViewById(R.id.txtMatchTime)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MatchViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_match_bet, parent, false)
        return MatchViewHolder(view)
    }

    override fun onBindViewHolder(holder: MatchViewHolder, position: Int) {
        var match = matches[position]

        holder.txtLocal.text = match.local.name
        holder.txtVisitor.text = match.visitor.name
        holder.txtMatchTime.text = match.dateTimeText
        Glide.with(holder.imgLocal).load(match.local.flagUrl).into(holder.imgLocal)
        Glide.with(holder.imgVisitor).load(match.visitor.flagUrl).into(holder.imgVisitor)
    }

    override fun getItemCount(): Int = matches.size

    fun updateMatches(newMatches: List<Match>) {
        matches = newMatches
        notifyDataSetChanged()
    }
}