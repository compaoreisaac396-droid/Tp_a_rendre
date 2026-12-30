package com.example.tp_a_rendre

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class ProgressView(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    var progression = 0
        set(value) {
            field = value.coerceIn(0, 100)
            contentDescription = "Progression : $field %"
            invalidate()
        }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val density = resources.displayMetrics.density
        val cx = width / 2f
        val cy = height / 2f
        val stroke = 12f * density
        val radius = (minOf(width, height) / 2f - stroke).coerceAtLeast(0f)

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = stroke
        paint.color = Color.LTGRAY
        canvas.drawCircle(cx, cy, radius, paint)

        paint.color = Color.rgb(6, 73, 140)
        canvas.drawArc(
            cx - radius, cy - radius, cx + radius, cy + radius,
            -90f, 360f * progression / 100f, false, paint
        )

        paint.style = Paint.Style.FILL
        paint.textSize = 24f * resources.displayMetrics.scaledDensity
        paint.textAlign = Paint.Align.CENTER
        canvas.drawText("$progression %", cx, cy - (paint.ascent() + paint.descent()) / 2f, paint)
    }
}