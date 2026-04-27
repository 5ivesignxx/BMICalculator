package com.startups123.bmicalculator

// Enum representing BMI categories
enum class BMICategory {
    UNDERWEIGHT,
    NORMAL,
    OVERWEIGHT,
    OBESE
}

// Enum representing gender
enum class Gender {
    MALE,
    FEMALE
}

// OOP class encapsulating user data and BMI logic
class BMICalculator(
    val age: Int,
    val gender: Gender,
    val weightKg: Double,
    val heightCm: Double
) {

    // Calculated BMI property (lazy, computed once on first access)
    val bmi: Double by lazy {
        calculateBMI()
    }

    // BMI Category based on calculated BMI
    val category: BMICategory by lazy {
        classifyBMI(bmi)
    }

    // Core BMI formula: weight(kg) / height(m)^2
    private fun calculateBMI(): Double {
        val heightM = heightCm / 100.0
        return weightKg / (heightM * heightM)
    }

    // BMI classification using WHO standard ranges
    private fun classifyBMI(bmi: Double): BMICategory {
        return when {
            bmi < 18.5               -> BMICategory.UNDERWEIGHT
            bmi < 25.0               -> BMICategory.NORMAL
            bmi < 30.0               -> BMICategory.OVERWEIGHT
            else                     -> BMICategory.OBESE
        }
    }

    // Returns the human-readable result message
    fun getResultMessage(): String {
        return when (category) {
            BMICategory.UNDERWEIGHT  -> "You are Underweight"
            BMICategory.NORMAL       -> "Your Weight is Normal"
            BMICategory.OVERWEIGHT   -> "You are Overweight"
            BMICategory.OBESE        -> "You are Obese"
        }
    }

    // Returns the BMI range description for the category
    fun getBMIRangeDescription(): String {
        return when (category) {
            BMICategory.UNDERWEIGHT  -> "BMI Range: Below 18.5"
            BMICategory.NORMAL       -> "BMI Range: 18.5 – 24.9"
            BMICategory.OVERWEIGHT   -> "BMI Range: 25.0 – 29.9"
            BMICategory.OBESE        -> "BMI Range: 30.0 and above"
        }
    }

    // Returns true if BMI is in healthy range
    fun isHealthy(): Boolean = category == BMICategory.NORMAL
}
