package com.startups123.bmicalculator

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private lateinit var etAge: TextInputEditText
    private lateinit var etWeight: TextInputEditText
    private lateinit var etHeight: TextInputEditText
    private lateinit var rgGender: RadioGroup
    private lateinit var rbMale: RadioButton
    private lateinit var rbFemale: RadioButton
    private lateinit var btnCalculate: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupClickListener()
    }

    private fun initViews() {
        etAge       = findViewById(R.id.etAge)
        etWeight    = findViewById(R.id.etWeight)
        etHeight    = findViewById(R.id.etHeight)
        rgGender    = findViewById(R.id.rgGender)
        rbMale      = findViewById(R.id.rbMale)
        rbFemale    = findViewById(R.id.rbFemale)
        btnCalculate = findViewById(R.id.btnCalculate)
    }

    private fun setupClickListener() {
        btnCalculate.setOnClickListener {
            if (validateInputs()) {
                calculateAndNavigate()
            }
        }
    }

    private fun validateInputs(): Boolean {
        val ageStr    = etAge.text.toString().trim()
        val weightStr = etWeight.text.toString().trim()
        val heightStr = etHeight.text.toString().trim()

        if (ageStr.isEmpty()) {
            etAge.error = "Please enter your age"
            return false
        }
        if (weightStr.isEmpty()) {
            etWeight.error = "Please enter your weight"
            return false
        }
        if (heightStr.isEmpty()) {
            etHeight.error = "Please enter your height"
            return false
        }
        if (rgGender.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Please select your gender", Toast.LENGTH_SHORT).show()
            return false
        }

        val age    = ageStr.toIntOrNull()
        val weight = weightStr.toDoubleOrNull()
        val height = heightStr.toDoubleOrNull()

        if (age == null || age <= 0 || age > 120) {
            etAge.error = "Enter a valid age (1–120)"
            return false
        }
        if (weight == null || weight <= 0 || weight > 500) {
            etWeight.error = "Enter a valid weight (kg)"
            return false
        }
        if (height == null || height <= 0 || height > 300) {
            etHeight.error = "Enter a valid height (cm)"
            return false
        }

        return true
    }

    private fun calculateAndNavigate() {
        val age    = etAge.text.toString().trim().toInt()
        val weight = etWeight.text.toString().trim().toDouble()
        val height = etHeight.text.toString().trim().toDouble()
        val gender = if (rbMale.isChecked) Gender.MALE else Gender.FEMALE

        // Create BMI Calculator object (OOP usage)
        val calculator = BMICalculator(
            age      = age,
            gender   = gender,
            weightKg = weight,
            heightCm = height
        )

        // Navigate to result screen, passing all needed data
        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra(EXTRA_BMI,          calculator.bmi)
            putExtra(EXTRA_CATEGORY,     calculator.category.name)
            putExtra(EXTRA_MESSAGE,      calculator.getResultMessage())
            putExtra(EXTRA_RANGE,        calculator.getBMIRangeDescription())
            putExtra(EXTRA_AGE,          age)
            putExtra(EXTRA_GENDER,       gender.name)
            putExtra(EXTRA_WEIGHT,       weight)
            putExtra(EXTRA_HEIGHT,       height)
        }
        startActivity(intent)
    }

    companion object {
        const val EXTRA_BMI      = "extra_bmi"
        const val EXTRA_CATEGORY = "extra_category"
        const val EXTRA_MESSAGE  = "extra_message"
        const val EXTRA_RANGE    = "extra_range"
        const val EXTRA_AGE      = "extra_age"
        const val EXTRA_GENDER   = "extra_gender"
        const val EXTRA_WEIGHT   = "extra_weight"
        const val EXTRA_HEIGHT   = "extra_height"
    }
}
