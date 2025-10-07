package com.example.homework61

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework61.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val image = binding.imageView
        image.setImageResource(R.drawable.image1)
        binding.locationName.text = getString(R.string.location_name_andes_mountain)
        binding.locationConinent.text = getString(R.string.location_south_america)
        binding.priceTxtView.text = getString(R.string.price_200)
        binding.timeTxtView.text = getString(R.string.hours)
        binding.timeTxtView.text = getString(R.string.hours)
        binding.temperatureTxtView.text = getString(R.string.temperature_16_c)
        binding.rateTxtView.text = getString(R.string.rate_4_5_star)
        binding.descriptionText.text = getString(R.string.description_text_view)
        binding.bookBtn.text = getString(R.string.book_now_btn)
        binding.descriptionText.text = getString(R.string.description_text_view)

    }
}