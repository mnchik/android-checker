package com.example.prime

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.prime.PrimeCheck.Result
import com.example.prime.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.checkBtn.setOnClickListener { show() }
    }

    private fun show() {
        val result = PrimeCheck.evaluate(binding.editText.text.toString())

        binding.answer.text = when (result) {
            is Result.Verdict -> getString(
                if (result.isPrime) R.string.prime else R.string.not_prime
            )
            Result.InvalidInput -> getString(R.string.error_input)
        }
    }
}
