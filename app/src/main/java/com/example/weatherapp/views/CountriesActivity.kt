package com.example.weatherapp.views

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.weatherapp.adapters.CountriesAdapter
import com.example.weatherapp.controllers.CountryController
import com.example.weatherapp.databinding.ActivityCountriesBinding
import com.example.weatherapp.models.Country

class CountriesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCountriesBinding
    private val countryController = CountryController()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCountriesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val region = intent.getStringExtra("REGION_NAME") ?: ""
        binding.rvCountries.layoutManager = LinearLayoutManager(this)
        binding.pbLoadingCountries.visibility = View.VISIBLE

        countryController.getCountriesByRegion(region) { countries ->
            binding.pbLoadingCountries.visibility = View.GONE
            if (countries == null) {
                Toast.makeText(this, "Error al cargar países", Toast.LENGTH_LONG).show()
                return@getCountriesByRegion
            }
            binding.rvCountries.adapter = CountriesAdapter(countries) { country ->
                val intent = Intent(this, CountryDetailActivity::class.java)
                intent.putExtra("COUNTRY_DATA", country)
                startActivity(intent)
            }
        }
    }
}