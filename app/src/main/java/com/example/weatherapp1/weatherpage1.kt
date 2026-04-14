package com.example.weatherapp1

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WeatherScreen2(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF72EAFF),
                        Color(0xFF72C2FF),
                        Color(0xFF003888)
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 80.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "El Salvador",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "25°C",
                color = Color.White,
                fontSize = 86.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(40.dp))

            WeatherCompassIcon(modifier = Modifier.size(160.dp))

            Spacer(modifier = Modifier.height(60.dp))

            WeatherInfoCard()

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = { },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .padding(horizontal = 32.dp)
                    .height(54.dp)
            ) {
                Text(
                    text = "ACTUALIZAR",
                    color = Color(0xFF0056B3),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun WeatherCompassIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val center = Offset(size.width / 2, size.height / 2)
        val radius = size.minDimension / 2
        val starOuterRadius = radius * 0.75f
        val starInnerRadius = radius * 0.25f

        // Outer circular rings
        drawCircle(
            color = Color.White.copy(alpha = 0.2f),
            radius = radius,
            center = center,
            style = Stroke(width = 2.dp.toPx())
        )
        drawCircle(
            color = Color.White.copy(alpha = 0.1f),
            radius = radius * 0.85f,
            center = center,
            style = Stroke(width = 1.dp.toPx())
        )

        // 4-pointed star (Compass needle)
        val starPath = Path().apply {
            moveTo(center.x, center.y - starOuterRadius) // Top
            lineTo(center.x + starInnerRadius, center.y - starInnerRadius)
            lineTo(center.x + starOuterRadius, center.y) // Right
            lineTo(center.x + starInnerRadius, center.y + starInnerRadius)
            lineTo(center.x, center.y + starOuterRadius) // Bottom
            lineTo(center.x - starInnerRadius, center.y + starInnerRadius)
            lineTo(center.x - starOuterRadius, center.y) // Left
            lineTo(center.x - starInnerRadius, center.y - starInnerRadius)
            close()
        }

        drawPath(
            path = starPath,
            color = Color.White.copy(alpha = 0.8f),
            style = Stroke(width = 3.dp.toPx())
        )
        drawPath(
            path = starPath,
            color = Color.White.copy(alpha = 0.15f)
        )

        // Small center circle
        drawCircle(
            color = Color.White.copy(alpha = 0.4f),
            radius = starInnerRadius * 0.6f,
            center = center
        )
    }
}

@Composable
fun WeatherInfoCard(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp)
            .background(Color.White.copy(alpha = 0.15f), RoundedCornerShape(16.dp))
            .padding(vertical = 20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            WeatherStat(
                label = "Hum",
                value = "65%"
            )
            WeatherStat(
                label = "Viento",
                value = "12 km/h"
            )
            WeatherStat(
                label = "Lluvia",
                value = "10%"
            )
        }
    }
}

@Composable
fun WeatherStat(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = label,
            color = Color.White.copy(alpha = 0.7f),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            color = Color.White,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherScreen2Preview() {
    MaterialTheme {
        WeatherScreen2()
    }
}