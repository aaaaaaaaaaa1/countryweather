package com.example.weatherapp.views

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.weatherapp.databinding.ActivityCountryDetailBinding
import com.example.weatherapp.models.Country
import com.bumptech.glide.Glide
import java.text.NumberFormat
import java.util.*

class CountryDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCountryDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCountryDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val country = intent.getSerializableExtra("COUNTRY_DATA") as? Country
        if (country == null) {
            Toast.makeText(this, "No se pudo cargar el país.", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        binding.tvOfficialName.text = country.name.official
        binding.tvCommonName.text = country.name.common
        binding.tvRegion.text = country.region
        binding.tvSubregion.text = country.subregion ?: "Sin subregión"
        binding.tvPopulation.text = NumberFormat.getInstance(Locale.getDefault()).format(country.population)
        binding.tvISO2.text = country.cca2
        binding.tvISO3.text = country.cca3
        binding.tvCapital.text = country.capital?.joinToString() ?: "Sin capital"
        binding.tvCurrencies.text = country.currencies?.values?.joinToString { it.name ?: "" } ?: "Sin monedas"
        binding.tvLanguages.text = country.languages?.values?.joinToString() ?: "Sin idiomas"
        binding.tvCoordinates.text = country.latlng?.joinToString(", ") ?: "Sin coordenadas"
        Glide.with(this).load(country.flags.png).into(binding.imgFlag)

        // Aquí puedes llamar a tu función fetchWeatherData(capital) si quieres mostrar el clima.
        // Por ejemplo: fetchWeatherData(country.capital?.firstOrNull() ?: "")
        // Si ya tienes la integración, llama aquí y muestra los datos de clima en la misma pantalla.
    }
}