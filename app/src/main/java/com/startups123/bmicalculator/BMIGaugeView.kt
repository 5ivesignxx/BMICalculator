package com.startups123.bmicalculator

import android.content.Context
import android.graphics.*
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

/**
 * Custom View that renders a semicircular BMI gauge with a needle pointer.
 * Zones: Underweight (blue) | Normal (green) | Overweight (orange) | Obese (red)
 */
class BMIGaugeView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var bmiValue: Float = 22f  // default

    // Paint objects
    private val arcPaint     = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.STROKE }
    private val needlePaint  = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#212121")
        strokeWidth = 6f
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
    }
    private val circlePaint  = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#212121")
        style = Paint.Style.FILL
    }
    private val textPaint    = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#616161")
        textSize = 28f
        textAlign = Paint.Align.CENTER
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    private val labelPaint   = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.parseColor("#9E9E9E")
        textSize = 22f
        textAlign = Paint.Align.CENTER
    }

    // Zone boundaries (in angle degrees, 180° sweep from left to right)
    // BMI range mapped: 10 → 40+ across 180 degrees
    private val zones = listOf(
        Triple(Color.parseColor("#42A5F5"), 10f, 18.5f),  // Underweight – blue
        Triple(Color.parseColor("#66BB6A"), 18.5f, 25f),  // Normal      – green
        Triple(Color.parseColor("#FFA726"), 25f, 30f),    // Overweight  – orange
        Triple(Color.parseColor("#EF5350"), 30f, 40f)     // Obese       – red
    )

    fun setBMI(bmi: Float) {
        bmiValue = bmi.coerceIn(10f, 40f)
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w        = width.toFloat()
        val h        = height.toFloat()
        val cx       = w / 2f
        val cy       = h * 0.80f          // push centre toward bottom
        val radius   = min(cx, cy) * 0.80f
        val stroke   = radius * 0.22f

        arcPaint.strokeWidth = stroke

        val oval = RectF(cx - radius, cy - radius, cx + radius, cy + radius)

        // Draw each colour zone arc
        zones.forEach { (colour, bmiStart, bmiEnd) ->
            arcPaint.color = colour
            val startAngle = bmiToAngle(bmiStart)
            val sweepAngle = bmiToAngle(bmiEnd) - startAngle
            canvas.drawArc(oval, startAngle, sweepAngle, false, arcPaint)
        }

        // Draw zone labels
        drawZoneLabel(canvas, cx, cy, radius, 14.25f, "Under\nweight", Color.parseColor("#42A5F5"))
        drawZoneLabel(canvas, cx, cy, radius, 21.75f, "Normal", Color.parseColor("#66BB6A"))
        drawZoneLabel(canvas, cx, cy, radius, 27.5f, "Over\nweight", Color.parseColor("#FFA726"))
        drawZoneLabel(canvas, cx, cy, radius, 35f, "Obese", Color.parseColor("#EF5350"))

        // Draw the needle
        val needleAngle = Math.toRadians(bmiToAngle(bmiValue).toDouble())
        val innerR = radius - stroke / 2f - 10f
        val nx = cx + innerR * cos(needleAngle).toFloat()
        val ny = cy + innerR * sin(needleAngle).toFloat()
        canvas.drawLine(cx, cy, nx, ny, needlePaint)

        // Centre pivot circle
        canvas.drawCircle(cx, cy, stroke * 0.22f, circlePaint)

        // BMI value text below gauge
        textPaint.textSize = radius * 0.30f
        canvas.drawText(String.format("%.1f", bmiValue), cx, cy + radius * 0.25f, textPaint)
        labelPaint.textSize = radius * 0.16f
        canvas.drawText("BMI", cx, cy + radius * 0.42f, labelPaint)
    }

    /**
     * Maps a BMI value (10–40) to an arc angle (180°–360°).
     * The gauge sweeps from left (180°) to right (360°/0°) across the top.
     */
    private fun bmiToAngle(bmi: Float): Float {
        val clamped = bmi.coerceIn(10f, 40f)
        val fraction = (clamped - 10f) / (40f - 10f)
        return 180f + fraction * 180f
    }

    /**
     * Draws a text label at the midpoint angle of a BMI range on the gauge.
     */
    private fun drawZoneLabel(
        canvas: Canvas, cx: Float, cy: Float, radius: Float,
        bmiMid: Float, label: String, color: Int
    ) {
        labelPaint.color = color
        labelPaint.textSize = radius * 0.12f
        val angleRad = Math.toRadians(bmiToAngle(bmiMid).toDouble())
        val labelR   = radius * 1.18f
        val lx = cx + labelR * cos(angleRad).toFloat()
        val ly = cy + labelR * sin(angleRad).toFloat()
        val lines = label.split("\n")
        val lineH = labelPaint.textSize * 1.2f
        val startY = ly - (lines.size - 1) * lineH / 2f
        lines.forEachIndexed { i, line ->
            canvas.drawText(line, lx, startY + i * lineH, labelPaint)
        }
    }
}
