package com.hybrid.flowtrack.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

@Composable
fun DonutChart(
    size: Dp,
    target: Float,
    save: Float,
) {
    val percentage = ((save / target) * 100).roundToInt()
    val stroke = 50f
    Box(
        modifier = Modifier.padding(vertical = (stroke / 2).dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier.size(size)
        ) {
            var startAngle = -90f
            drawArc(
                color = Color.LightGray,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(
                    width = stroke
                )
            )
            if (target > 0f) {
                val sweepAngle = save / target * 360f
                drawArc(
                    color = Color.Red,
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = false,
                    style = Stroke(
                        width = stroke
                    )
                )
            }
        }
        Text(
            text = "$percentage %",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )
    }
}