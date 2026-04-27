package com.startups123.bmicalculator

import org.junit.Assert.*
import org.junit.Test

class BMICalculatorTest {

    @Test
    fun `normal weight is classified correctly`() {
        val calc = BMICalculator(age = 30, gender = Gender.MALE, weightKg = 70.0, heightCm = 175.0)
        assertEquals(BMICategory.NORMAL, calc.category)
    }

    @Test
    fun `underweight is classified correctly`() {
        val calc = BMICalculator(age = 25, gender = Gender.FEMALE, weightKg = 45.0, heightCm = 170.0)
        assertEquals(BMICategory.UNDERWEIGHT, calc.category)
    }

    @Test
    fun `overweight is classified correctly`() {
        val calc = BMICalculator(age = 40, gender = Gender.MALE, weightKg = 90.0, heightCm = 175.0)
        assertEquals(BMICategory.OVERWEIGHT, calc.category)
    }

    @Test
    fun `obese is classified correctly`() {
        val calc = BMICalculator(age = 45, gender = Gender.MALE, weightKg = 110.0, heightCm = 170.0)
        assertEquals(BMICategory.OBESE, calc.category)
    }

    @Test
    fun `bmi formula is correct`() {
        val calc = BMICalculator(age = 30, gender = Gender.MALE, weightKg = 70.0, heightCm = 175.0)
        val expected = 70.0 / (1.75 * 1.75)
        assertEquals(expected, calc.bmi, 0.01)
    }
}
