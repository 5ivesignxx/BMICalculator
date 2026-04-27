package com.startups123.bmicalculator

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.button.MaterialButton

class ResultActivity : AppCompatActivity() {

    private lateinit var tvBMIValue: TextView
    private lateinit var tvResultMessage: TextView
    private lateinit var tvBMIRange: TextView
    private lateinit var tvUserSummary: TextView
    private lateinit var tvCategoryLabel: TextView
    private lateinit var cardResult: CardView
    private lateinit var btnRecalculate: MaterialButton
    private lateinit var bmiGauge: BMIGaugeView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        initViews()
        displayResults()
        setupClickListeners()
    }

    private fun initViews() {
        tvBMIValue      = findViewById(R.id.tvBMIValue)
        tvResultMessage = findViewById(R.id.tvResultMessage)
        tvBMIRange      = findViewById(R.id.tvBMIRange)
        tvUserSummary   = findViewById(R.id.tvUserSummary)
        tvCategoryLabel = findViewById(R.id.tvCategoryLabel)
        cardResult      = findViewById(R.id.cardResult)
        btnRecalculate  = findViewById(R.id.btnRecalculate)
        bmiGauge        = findViewById(R.id.bmiGauge)
    }

    private fun displayResults() {
        val bmi      = intent.getDoubleExtra(MainActivity.EXTRA_BMI, 0.0)
        val category = intent.getStringExtra(MainActivity.EXTRA_CATEGORY) ?: ""
        val message  = intent.getStringExtra(MainActivity.EXTRA_MESSAGE) ?: ""
        val range    = intent.getStringExtra(MainActivity.EXTRA_RANGE) ?: ""
        val age      = intent.getIntExtra(MainActivity.EXTRA_AGE, 0)
        val gender   = intent.getStringExtra(MainActivity.EXTRA_GENDER) ?: ""
        val weight   = intent.getDoubleExtra(MainActivity.EXTRA_WEIGHT, 0.0)
        val height   = intent.getDoubleExtra(MainActivity.EXTRA_HEIGHT, 0.0)

        // Format BMI to 1 decimal place
        val bmiFormatted = String.format("%.1f", bmi)
        tvBMIValue.text = bmiFormatted

        // Set category label
        tvCategoryLabel.text = category.replace("_", " ")

        // Use when (Kotlin) to set colour based on BMI category
        val bmiCategory = BMICategory.valueOf(category)
        when (bmiCategory) {
            BMICategory.UNDERWEIGHT -> {
                tvResultMessage.setTextColor(Color.parseColor("#E53935")) // Red
                cardResult.setCardBackgroundColor(Color.parseColor("#FFEBEE"))
                tvCategoryLabel.setTextColor(Color.parseColor("#E53935"))
            }
            BMICategory.NORMAL -> {
                tvResultMessage.setTextColor(Color.parseColor("#2E7D32")) // Green
                cardResult.setCardBackgroundColor(Color.parseColor("#E8F5E9"))
                tvCategoryLabel.setTextColor(Color.parseColor("#2E7D32"))
            }
            BMICategory.OVERWEIGHT -> {
                tvResultMessage.setTextColor(Color.parseColor("#E65100")) // Deep Orange
                cardResult.setCardBackgroundColor(Color.parseColor("#FFF3E0"))
                tvCategoryLabel.setTextColor(Color.parseColor("#E65100"))
            }
            BMICategory.OBESE -> {
                tvResultMessage.setTextColor(Color.parseColor("#B71C1C")) // Dark Red
                cardResult.setCardBackgroundColor(Color.parseColor("#FFEBEE"))
                tvCategoryLabel.setTextColor(Color.parseColor("#B71C1C"))
            }
        }

        tvResultMessage.text = message
        tvBMIRange.text      = range

        val genderDisplay = gender.lowercase().replaceFirstChar { it.uppercase() }
        tvUserSummary.text =
            "Age: $age  •  Gender: $genderDisplay  •  Weight: ${weight}kg  •  Height: ${height}cm"

        // Update the custom gauge view
        bmiGauge.setBMI(bmi.toFloat())
    }

    private fun setupClickListeners() {
        btnRecalculate.setOnClickListener {
            finish() // go back to input screen
        }
    }
}
