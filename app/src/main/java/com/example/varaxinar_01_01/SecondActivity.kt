package com.example.varaxinar_01_01

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    // Единицы измерения и их множители (в байтах)
    private val units = arrayOf("Байт", "Килобайт", "Мегабайт", "Гигабайт")
    private val multipliers = doubleArrayOf(1.0, 1024.0, 1024.0 * 1024, 1024.0 * 1024 * 1024)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupSpinners()
        setupCalculateButton()
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, units).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        binding.spinnerFrom.adapter = adapter
        binding.spinnerTo.adapter = adapter

        // По умолчанию: из Байт → в Килобайт
        binding.spinnerFrom.setSelection(0)
        binding.spinnerTo.setSelection(1)
    }

    private fun setupCalculateButton() {
        binding.calculate.setOnClickListener {
            calculate()
        }
    }

    private fun calculate() {
        val inputText = binding.inputNumber.text.toString().trim()

        if (inputText.isEmpty()) {
            Toast.makeText(this, "Введите число", Toast.LENGTH_SHORT).show()
            return
        }

        val inputValue = try {
            inputText.toDouble()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Некорректное число", Toast.LENGTH_SHORT).show()
            return
        }

        if (inputValue < 0) {
            Toast.makeText(this, "Введите неотрицательное число", Toast.LENGTH_SHORT).show()
            return
        }

        val fromIndex = binding.spinnerFrom.selectedItemPosition
        val toIndex = binding.spinnerTo.selectedItemPosition

        // Переводим в байты, затем в целевую единицу
        val inBytes = inputValue * multipliers[fromIndex]
        val result = inBytes / multipliers[toIndex]

        // Форматируем: убираем лишние нули (1.0 → 1, 1.5 → 1.5)
        val df = DecimalFormat("#.########")
        val resultStr = df.format(result)

        binding.resultValue.setText(resultStr)
    }
}