package com.example.prathamchikitse

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EmergencyAdapter(
    private var emergencies: List<Emergency>,
    private var kannada: Boolean,
    private val onClick: (Emergency) -> Unit
) : RecyclerView.Adapter<EmergencyAdapter.EmergencyViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmergencyViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_emergency, parent, false)
        return EmergencyViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmergencyViewHolder, position: Int) {
        val emergency = emergencies[position]
        holder.title.text = if (kannada) emergency.titleKn else emergency.titleEn
        holder.badge.text = emergency.titleEn.take(2).uppercase(LocaleProvider.english)
        holder.itemView.setOnClickListener { onClick(emergency) }
    }

    override fun getItemCount(): Int = emergencies.size

    fun setLanguage(kannada: Boolean) {
        this.kannada = kannada
        notifyDataSetChanged()
    }

    class EmergencyViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val badge: TextView = view.findViewById(R.id.tvBadge)
        val title: TextView = view.findViewById(R.id.tvTitle)
    }
}

object LocaleProvider {
    val english = java.util.Locale.ENGLISH
}
