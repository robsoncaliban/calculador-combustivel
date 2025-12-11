package com.robsoncaliban.primeiroprojeto.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.robsoncaliban.primeiroprojeto.R
import com.robsoncaliban.primeiroprojeto.data.Viagem
import java.text.NumberFormat
import java.util.Locale

class TripAdapter(private var trips: List<Viagem>) : RecyclerView.Adapter<TripAdapter.TripViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TripViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_trip, parent, false)
        return TripViewHolder(view)
    }

    override fun onBindViewHolder(holder: TripViewHolder, position: Int) {
        val trip = trips[position]
        holder.bind(trip)
    }

    override fun getItemCount(): Int {
        return trips.size
    }

    fun updateTrips(newTrips: List<Viagem>) {
        trips = newTrips
        notifyDataSetChanged()
    }

    inner class TripViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tripName: TextView = itemView.findViewById(R.id.textview_trip_name)
        private val tripCost: TextView = itemView.findViewById(R.id.textview_trip_cost)

        fun bind(trip: Viagem) {
            tripName.text = trip.nome
            val format = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
            tripCost.text = format.format(trip.custo)
        }
    }
}
