package com.example.financeflow

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun FinanceChart(
    title: String,
    data: Map<String, Double>, // Название категории -> Сумма
    modifier: Modifier = Modifier
) {
    val total = data.values.sumOf { Math.abs(it) }.toFloat()

    // Получаем список категорий (все из Constants.kt)
    val allCategories = FinanceData.expenseCategories + FinanceData.incomeCategories

    Column(
        modifier = modifier.padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)

        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(top = 8.dp)) {
            Canvas(modifier = Modifier.size(130.dp)) {
                var startAngle = -90f
                if (total == 0f) {
                    drawArc(Color.DarkGray, 0f, 360f, false, style = Stroke(width = 12.dp.toPx()))
                } else {
                    data.forEach { (categoryName, value) ->
                        // Ищем цвет категории в нашем справочнике
                        val categoryColor = allCategories.find { it.name == categoryName }?.color ?: Color.Gray
                        val sweepAngle = (Math.abs(value).toFloat() / total) * 360f

                        drawArc(
                            color = categoryColor,
                            startAngle = startAngle,
                            sweepAngle = sweepAngle,
                            useCenter = false,
                            style = Stroke(width = 12.dp.toPx(), cap = StrokeCap.Round)
                        )
                        startAngle += sweepAngle
                    }
                }
            }
            Text("${total.toInt()} ₽", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}