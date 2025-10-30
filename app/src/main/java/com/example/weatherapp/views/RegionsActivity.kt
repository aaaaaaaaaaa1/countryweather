package com.example.weatherapp.views

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.weatherapp.adapters.RegionsAdapter
import com.example.weatherapp.controllers.CountryController
import com.example.weatherapp.databinding.ActivityRegionsBinding

class RegionsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegionsBinding
    private val countryController = CountryController()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegionsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvRegions.layoutManager = LinearLayoutManager(this)
        binding.pbLoadingRegions.visibility = android.view.View.VISIBLE

        // Cargar todos los países y extraer regiones
        countryController.getAllCountries { countries ->
            binding.pbLoadingRegions.visibility = android.view.View.GONE
            if (countries == null) {
                Toast.makeText(this, "Error al cargar regiones", Toast.LENGTH_LONG).show()
                return@getAllCountries
            }
            // Extraer regiones únicas y no vacías
            val regions = countries.map { it.region }
                .filter { it.isNotEmpty() }
                .distinct()
                .sorted()
            if (regions.isEmpty()) {
                Toast.makeText(this, "No se encontraron regiones", Toast.LENGTH_LONG).show()
            }
            binding.rvRegions.adapter = RegionsAdapter(regions) { region ->
                val intent = Intent(this, CountriesActivity::class.java)
                intent.putExtra("REGION_NAME", region)
                startActivity(intent)
            }
        }
    }
}