package com.example.pr13_5

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pr13_5.databinding.ActivityCityBinding

class CityActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_CITY_NAME = "CITY_NAME"
        const val EXTRA_POPULATION = "POPULATION"
    }

    private lateinit var binding: ActivityCityBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val cityName = intent.getStringExtra(EXTRA_CITY_NAME).orEmpty()
        val population = intent.getIntExtra(EXTRA_POPULATION, 0)

        binding.cityNameTextView.text =
            getString(R.string.city_name_template, cityName)

        binding.cityPopulationTextView.text =
            getString(R.string.population_template, population)

        binding.backButton.setOnClickListener {
            finish()
        }
    }
}