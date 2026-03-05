package com.example.financeflow

import androidx.compose.ui.graphics.Color

data class Category(val name: String, val color: Color, val icon: String)

object FinanceData {
    val expenseCategories = listOf(
        Category("Продукты", Color(0xFFFF9800), "🛒"),
        Category("Транспорт", Color(0xFF2196F3), "🚕"),
        Category("Жилье", Color(0xFF9C27B0), "🏠"),
        Category("Развлечения", Color(0xFFE91E63), "🎬"),
        Category("Здоровье", Color(0xFFF44336), "💊"),
        Category("Связь", Color(0xFF00BCD4), "📱")
    )

    val incomeCategories = listOf(
        Category("Зарплата", Color(0xFF4CAF50), "💰"),
        Category("Фриланс", Color(0xFF8BC34A), "💻"),
        Category("Подарки", Color(0xFFFFEB3B), "🎁"),
        Category("Инвестиции", Color(0xFF009688), "📈")
    )
}