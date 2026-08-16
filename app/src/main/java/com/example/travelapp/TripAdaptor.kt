package com.example.travelapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.TextView

class TripAdapter(
    private val activity: MyTripsActivity,
    private val trips: List<Trip>
) : ArrayAdapter<Trip>(
    activity,
    R.layout.item_trip,
    trips
) {

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val view = convertView ?: LayoutInflater
            .from(activity)
            .inflate(
                R.layout.item_trip,
                parent,
                false
            )

        val tvTripDetails =
            view.findViewById<TextView>(
                R.id.tvTripDetails
            )

        val btnEditTrip =
            view.findViewById<Button>(
                R.id.btnEditTrip
            )

        val btnDeleteTrip =
            view.findViewById<Button>(
                R.id.btnDeleteTrip
            )

        val trip = trips[position]

        tvTripDetails.text =
            """
            Destination: ${trip.destination}
            
            Start Date: ${trip.startDate}
            
            End Date: ${trip.endDate}
            
            Budget: ₹${trip.budget}
            """.trimIndent()

        btnEditTrip.setOnClickListener {
            activity.editTrip(trip)
        }

        btnDeleteTrip.setOnClickListener {
            activity.deleteTrip(trip)
        }

        return view
    }
}