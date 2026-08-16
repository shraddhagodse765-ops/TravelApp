package com.example.travelapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ExploreActivity : AppCompatActivity() {

    private lateinit var tvDestinationInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_explore)

        val btnGoa = findViewById<Button>(R.id.btnGoa)
        val btnManali = findViewById<Button>(R.id.btnManali)
        val btnJaipur = findViewById<Button>(R.id.btnJaipur)
        val btnKashmir = findViewById<Button>(R.id.btnKashmir)
        val btnMumbai = findViewById<Button>(R.id.btnMumbai)

        tvDestinationInfo = findViewById(R.id.tvDestinationInfo)

        btnGoa.setOnClickListener {
            showDestination(
                "🌴 Goa",
                "Goa is famous for its beautiful beaches, " +
                        "sunsets, nightlife and Portuguese heritage.\n\n" +
                        "Famous places:\n" +
                        "• Baga Beach\n" +
                        "• Calangute Beach\n" +
                        "• Fort Aguada\n" +
                        "• Basilica of Bom Jesus\n\n" +
                        "Travel Tip: Carry sunscreen and comfortable clothes."
            )
        }

        btnManali.setOnClickListener {
            showDestination(
                "🏔️ Manali",
                "Manali is a beautiful mountain destination " +
                        "known for snow, valleys and adventure activities.\n\n" +
                        "Famous places:\n" +
                        "• Solang Valley\n" +
                        "• Rohtang area\n" +
                        "• Hadimba Temple\n" +
                        "• Old Manali\n\n" +
                        "Travel Tip: Carry warm clothes during winter."
            )
        }

        btnJaipur.setOnClickListener {
            showDestination(
                "🏰 Jaipur",
                "Jaipur is known as the Pink City and is famous " +
                        "for forts, palaces and Rajasthani culture.\n\n" +
                        "Famous places:\n" +
                        "• Amber Fort\n" +
                        "• Hawa Mahal\n" +
                        "• City Palace\n" +
                        "• Jantar Mantar\n\n" +
                        "Travel Tip: Try traditional Rajasthani food."
            )
        }

        btnKashmir.setOnClickListener {
            showDestination(
                "❄️ Kashmir",
                "Kashmir is known for its mountains, lakes, " +
                        "beautiful valleys and scenic landscapes.\n\n" +
                        "Famous places:\n" +
                        "• Dal Lake\n" +
                        "• Gulmarg\n" +
                        "• Pahalgam\n" +
                        "• Sonamarg\n\n" +
                        "Travel Tip: Carry warm clothes and comfortable shoes."
            )
        }

        btnMumbai.setOnClickListener {
            showDestination(
                "🌆 Mumbai",
                "Mumbai is India's major financial and entertainment " +
                        "city, famous for beaches, landmarks and street food.\n\n" +
                        "Famous places:\n" +
                        "• Gateway of India\n" +
                        "• Marine Drive\n" +
                        "• Elephanta Caves\n" +
                        "• Chhatrapati Shivaji Maharaj Terminus\n\n" +
                        "Travel Tip: Use local transport to explore the city."
            )
        }
    }

    private fun showDestination(
        name: String,
        details: String
    ) {
        tvDestinationInfo.text =
            "$name\n\n$details"
    }
}