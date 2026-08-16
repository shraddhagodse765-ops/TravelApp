package com.example.travelapp

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MyTripsActivity : AppCompatActivity() {

    private lateinit var listTrips: ListView
    private lateinit var etSearchTrips: EditText

    private var allTrips: List<Trip> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_my_trips)

        listTrips = findViewById(R.id.listTrips)
        etSearchTrips = findViewById(R.id.etSearchTrips)

        loadTrips()

        // Search trips
        etSearchTrips.addTextChangedListener(
            object : android.text.TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {

                    filterTrips(
                        s.toString()
                    )
                }

                override fun afterTextChanged(
                    s: android.text.Editable?
                ) {
                }
            }
        )
    }

    private fun loadTrips() {

        CoroutineScope(Dispatchers.IO).launch {

            val trips =
                TripDatabase
                    .getDatabase(applicationContext)
                    .tripDao()
                    .getAllTrips()

            withContext(Dispatchers.Main) {

                allTrips = trips

                displayTrips(allTrips)

                if (trips.isEmpty()) {

                    Toast.makeText(
                        this@MyTripsActivity,
                        "No trips saved yet",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun filterTrips(searchText: String) {

        val filteredTrips =
            if (searchText.trim().isEmpty()) {

                allTrips

            } else {

                allTrips.filter { trip ->

                    trip.destination
                        .contains(
                            searchText.trim(),
                            ignoreCase = true
                        )
                }
            }

        displayTrips(filteredTrips)
    }

    private fun displayTrips(
        trips: List<Trip>
    ) {

        val adapter = TripAdapter(
            this,
            trips
        )

        listTrips.adapter = adapter
    }

    fun editTrip(trip: Trip) {

        val intent = Intent(
            this,
            EditTripActivity::class.java
        )

        intent.putExtra(
            "tripId",
            trip.id
        )

        intent.putExtra(
            "destination",
            trip.destination
        )

        intent.putExtra(
            "startDate",
            trip.startDate
        )

        intent.putExtra(
            "endDate",
            trip.endDate
        )

        intent.putExtra(
            "budget",
            trip.budget
        )

        startActivity(intent)
    }

    fun deleteTrip(trip: Trip) {

        CoroutineScope(Dispatchers.IO).launch {

            TripDatabase
                .getDatabase(applicationContext)
                .tripDao()
                .deleteTrip(trip)

            withContext(Dispatchers.Main) {

                Toast.makeText(
                    this@MyTripsActivity,
                    "Trip deleted",
                    Toast.LENGTH_SHORT
                ).show()

                loadTrips()
            }
        }
    }

    override fun onResume() {
        super.onResume()

        if (::listTrips.isInitialized) {
            loadTrips()
        }
    }
}