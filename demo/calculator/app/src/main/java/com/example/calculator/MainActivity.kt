package com.example.calculator

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.calculator.Calculator.Operation
import com.example.calculator.Calculator.Result
import com.example.calculator.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.add.setOnClickListener { show(Operation.ADD) }
        binding.subtr.setOnClickListener { show(Operation.SUBTRACT) }
        binding.mul.setOnClickListener { show(Operation.MULTIPLY) }
        binding.divide.setOnClickListener { show(Operation.DIVIDE) }
    }

    private fun show(operation: Operation) {
        val result = Calculator.evaluate(
            binding.arg1.text.toString(),
            binding.arg2.text.toString(),
            operation
        )

        binding.answer.text = when (result) {
            is Result.Value -> result.number.toString()
            Result.InvalidInput -> getString(R.string.error_input)
            Result.DivisionByZero -> getString(R.string.error_zero)
        }

        binding.expression.text = getString(
            R.string.expression,
            binding.arg1.text.toString(),
            operation.sign,
            binding.arg2.text.toString()
        )
    }
}
