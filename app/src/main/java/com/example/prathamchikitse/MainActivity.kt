package com.example.prathamchikitse

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    private var kannada = false
    private lateinit var adapter: EmergencyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val repository = EmergencyRepository(this)
        val emergencies = repository.getEmergencies()
        val languageButton: Button = findViewById(R.id.btnLanguage)
        val hospitalsButton: Button = findViewById(R.id.btnHospitals)
        val emergencyList: RecyclerView = findViewById(R.id.rvEmergencies)

        adapter = EmergencyAdapter(emergencies, kannada) { emergency ->
            startActivity(
                Intent(this, EmergencyDetailActivity::class.java)
                    .putExtra(EmergencyDetailActivity.EXTRA_EMERGENCY_ID, emergency.id)
                    .putExtra(EmergencyDetailActivity.EXTRA_KANNADA, kannada)
            )
        }

        emergencyList.layoutManager = GridLayoutManager(this, 2)
        emergencyList.adapter = adapter

        languageButton.setOnClickListener {
            kannada = !kannada
            languageButton.text = if (kannada) "English" else "Kannada"
            adapter.setLanguage(kannada)
        }

        hospitalsButton.setOnClickListener {
            startActivity(Intent(this, HospitalFinderActivity::class.java))
        }
    }
}
