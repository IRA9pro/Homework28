package com.example.homework28

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.homework28.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val pref = CounterPref(this)

        if (pref.getCountSign())
            binding.button.setImageResource(R.drawable.img_plus)
        else binding.button.setImageResource(R.drawable.img_minus)

        binding.counter.text = pref.getCount().toString()

        binding.button.setOnClickListener {
            pref.count()
            binding.counter.text = pref.getCount().toString()
            if (pref.getCount() == 10) {
                pref.countSignDecrease()
                binding.button.setImageResource(R.drawable.img_minus)
            } else if (pref.getCount() == 0) {
                pref.countSignIncrease()
                binding.button.setImageResource(R.drawable.img_plus)
            }
        }
    }
}