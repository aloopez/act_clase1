package com.example.weatherapp1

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val TextSecondary = Color.White.copy(alpha = 0.7f)
private val CardBackground = Color.White.copy(alpha = 0.15f)

@Composable
fun WeatherScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFA0B5EB),
                        Color(0xFFEA52F8),
                        Color(0xFF0066FF)

                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(horizontal = 24.dp, vertical = 48.dp),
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
                fontSize = 80.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Soleado",
                color = TextSecondary,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(32.dp))

            HourlyForecastSection()

            Spacer(modifier = Modifier.height(24.dp))

            DetailsSection()

            Spacer(modifier = Modifier.height(24.dp))

            WeeklyForecastSection()
        }
    }
}

@Composable
fun HourlyForecastSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Pronóstico por hora",
            color = TextSecondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(sampleHourlyData) { item ->
                HourlyItem(item)
            }
        }
    }
}

@Composable
fun HourlyItem(item: HourlyForecastData, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text(
            text = item.time,
            color = Color.White,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        WeatherIconPlaceholder(color = item.iconColor)
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "${item.temp}°",
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun DetailsSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Detalles",
            color = TextSecondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(CardBackground, RoundedCornerShape(20.dp))
                .padding(20.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    DetailItem(
                        label = "Humedad",
                        value = "65%",
                        modifier = Modifier.weight(1f)
                    )
                    DetailItem(
                        label = "Viento",
                        value = "12 km/h",
                        alignment = Alignment.End,
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(modifier = Modifier.fillMaxWidth()) {
                    DetailItem(
                        label = "Presión",
                        value = "1012 hPa",
                        modifier = Modifier.weight(1f)
                    )
                    DetailItem(
                        label = "UV",
                        value = "5",
                        alignment = Alignment.End,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
fun DetailItem(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
    alignment: Alignment.Horizontal = Alignment.Start
) {
    Column(modifier = modifier, horizontalAlignment = alignment) {
        Text(text = label, color = TextSecondary, fontSize = 12.sp)
        Text(text = value, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun WeeklyForecastSection(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxWidth()) {
        Text(
            text = "Pronóstico semanal",
            color = TextSecondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(CardBackground, RoundedCornerShape(20.dp))
                .padding(horizontal = 20.dp, vertical = 8.dp)
        ) {
            Column {
                sampleWeeklyData.forEachIndexed { index, item ->
                    WeeklyItem(item)
                    if (index < sampleWeeklyData.size - 1) {
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 8.dp),
                            color = Color.White.copy(alpha = 0.1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WeeklyItem(item: WeeklyForecastData, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = item.day,
            color = Color.White,
            fontSize = 16.sp,
            modifier = Modifier.width(50.dp)
        )
        WeatherIconPlaceholder(color = item.iconColor, size = 32.dp)
        Text(
            text = "${item.maxTemp}° / ${item.minTemp}°",
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End,
            modifier = Modifier.width(80.dp)
        )
    }
}

@Composable
fun WeatherIconPlaceholder(color: Color, size: androidx.compose.ui.unit.Dp = 24.dp) {
    Box(
        modifier = Modifier
            .size(size)
            .background(color, RoundedCornerShape(4.dp))
    )
}

data class HourlyForecastData(val time: String, val iconColor: Color, val temp: Int)
data class WeeklyForecastData(val day: String, val iconColor: Color, val maxTemp: Int, val minTemp: Int)

val sampleHourlyData = listOf(
    HourlyForecastData("Ahora", Color(0xFFFFD600), 25),
    HourlyForecastData("14:00", Color(0xFFFFD600), 26),
    HourlyForecastData("16:00", Color(0xFFFFAB40), 24),
    HourlyForecastData("18:00", Color(0xFFFFAB40), 22),
    HourlyForecastData("20:00", Color(0xFFFFD600), 20)
)

val sampleWeeklyData = listOf(
    WeeklyForecastData("Lun", Color(0xFFFFD600), 28, 22),
    WeeklyForecastData("Mar", Color(0xFFFFAB40), 27, 21),
    WeeklyForecastData("Mié", Color(0xFF80D8FF), 26, 20),
    WeeklyForecastData("Jue", Color(0xFFFFAB40), 25, 19),
    WeeklyForecastData("Vie", Color(0xFF80D8FF), 24, 18)
)

@Preview(showBackground = true)
@Composable
fun WeatherScreenPreview() {
    MaterialTheme {
        WeatherScreen()
    }
}