package com.example.financeflow

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionScreen(onSave: (String, Double, String, Boolean) -> Unit) {
    var amount by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var isIncome by remember { mutableStateOf(false) }

    // Выбираем список категорий в зависимости от типа операции
    val currentCategories = if (isIncome) FinanceData.incomeCategories else FinanceData.expenseCategories
    var selectedCategory by remember { mutableStateOf(currentCategories[0]) }

    // Сбрасываем выбранную категорию при переключении Доход/Расход
    LaunchedEffect(isIncome) {
        selectedCategory = if (isIncome) FinanceData.incomeCategories[0] else FinanceData.expenseCategories[0]
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF1C1C1E))
            .padding(24.dp)
    ) {
        Text(
            text = "Новая операция",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        // Переключатель типа
        Row(modifier = Modifier.padding(vertical = 16.dp)) {
            FilterChip(
                selected = !isIncome,
                onClick = { isIncome = false },
                label = { Text("Расход") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFFE53935),
                    selectedLabelColor = Color.White
                )
            )
            Spacer(Modifier.width(8.dp))
            FilterChip(
                selected = isIncome,
                onClick = { isIncome = true },
                label = { Text("Доход") },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = Color(0xFF4CAF50),
                    selectedLabelColor = Color.White
                )
            )
        }

        Text("Выберите категорию:", color = Color.Gray, fontSize = 14.sp)

        // ТОТ САМЫЙ LazyRow, который вызывал ошибку
        LazyRow(modifier = Modifier.padding(vertical = 12.dp)) {
            items(currentCategories) { cat ->
                InputChip(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    label = { Text("${cat.icon} ${cat.name}") },
                    modifier = Modifier.padding(end = 8.dp),
                    colors = InputChipDefaults.inputChipColors(
                        selectedContainerColor = Color(0xFFFFD600),
                        labelColor = Color.White,
                        selectedLabelColor = Color.Black
                    )
                )
            }
        }

        OutlinedTextField(
            value = amount,
            onValueChange = { if (it.all { char -> char.isDigit() || char == '.' }) amount = it },
            label = { Text("Сумма") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFFFFD600)
            )
        )

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Комментарий") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFFFFD600)
            )
        )

        Button(
            onClick = {
                val sum = amount.toDoubleOrNull() ?: 0.0
                if (sum > 0 && title.isNotEmpty()) {
                    onSave(title, sum, selectedCategory.name, isIncome)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 24.dp)
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFD600)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Подтвердить", color = Color.Black, fontWeight = FontWeight.Bold)
        }
    }
}