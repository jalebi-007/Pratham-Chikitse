package com.example.prathamchikitse

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class HospitalFinderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hospital_finder)

        val hospitals = EmergencyRepository(this).getHospitals()
        val hospitalList: RecyclerView = findViewById(R.id.rvHospitals)
        hospitalList.layoutManager = LinearLayoutManager(this)
        hospitalList.adapter = HospitalAdapter(hospitals)
    }
}
