package com.example.pr13_5

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pr13_5.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.openCityButton.setOnClickListener {
            openCity()
        }

        binding.openMapButton.setOnClickListener {
            openMap()
        }
    }

    private fun openCity() {
        val cityName = binding.cityNameEditText.text.toString().trim()
        val population = binding.populationEditText.text.toString().toIntOrNull()

        if (cityName.isBlank()) {
            binding.cityNameEditText.error = getString(R.string.error_city)
            return
        }

        if (population == null || population <= 0) {
            binding.populationEditText.error =
                getString(R.string.error_population)
            return
        }

        val intent = Intent(this, CityActivity::class.java)

        intent.putExtra(CityActivity.EXTRA_CITY_NAME, cityName)
        intent.putExtra(CityActivity.EXTRA_POPULATION, population)

        startActivity(intent)
    }

    private fun openMap() {
        val cityName = binding.cityNameEditText.text.toString().trim()

        if (cityName.isBlank()) {
            binding.cityNameEditText.error = getString(R.string.error_city)
            return
        }

        val mapUrl = "https://www.google.com/maps/search/?api=1&query=${Uri.encode(cityName)}"

        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(mapUrl))

        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(this, R.string.map_error, Toast.LENGTH_SHORT).show()
        }
    }
}