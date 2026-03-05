package com.example.financeflow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val vm: FinanceViewModel = viewModel()
            val transactions by vm.transactions.collectAsState()
            var showSheet by remember { mutableStateOf(false) }

            MaterialTheme(colorScheme = darkColorScheme(primary = Color(0xFFFFD600))) {
                Scaffold(
                    containerColor = Color.Black,
                    floatingActionButton = {
                        FloatingActionButton(onClick = { showSheet = true }, containerColor = Color(0xFFFFD600)) {
                            Text("+", fontSize = 24.sp, color = Color.Black)
                        }
                    }
                ) { padding ->
                    Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp)) {
                        Text("Мои финансы", color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)

                        // График
                        val incomeTransactions = transactions.filter { it.isIncome }
                        val expenseTransactions = transactions.filter { !it.isIncome }

// Группировка данных


                        // Внутри MainActivity
                        // Находим это место в MainActivity (внутри Column)
                        val incomeMap = transactions.filter { it.isIncome }
                            .groupBy { it.category }
                            .mapValues { it.value.sumOf { t -> t.amount } }

                        val expenseMap = transactions.filter { !it.isIncome }
                            .groupBy { it.category }
                            .mapValues { it.value.sumOf { t -> t.amount } }

                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            // График Доходов
                            FinanceChart(
                                title = "Доходы",
                                data = incomeMap,
                                modifier = Modifier.weight(1f)
                            )

                            // График Расходов
                            FinanceChart(
                                title = "Расходы",
                                data = expenseMap,
                                modifier = Modifier.weight(1f)
                            )
                        }

                        // Список
                        LazyColumn {
                            items(transactions) { tx ->
                                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFF1C1C1E))) {
                                    Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Box(Modifier.size(40.dp).background(Color.DarkGray, CircleShape), contentAlignment = Alignment.Center) { Text(tx.category.take(1), color = Color.White) }
                                        Column(Modifier.padding(start = 16.dp).weight(1f)) {
                                            Text(tx.title, color = Color.White, fontWeight = FontWeight.Bold)
                                            Text(tx.category, color = Color.Gray, fontSize = 12.sp)
                                        }
                                        Text("${if (tx.isIncome) "+" else ""}${tx.amount.toInt()} ₽", color = if (tx.isIncome) Color.Green else Color.White)
                                    }
                                }
                            }
                        }
                    }

                    if (showSheet) {
                        ModalBottomSheet(onDismissRequest = { showSheet = false }) {
                            AddTransactionScreen { t, a, c, i ->
                                vm.addTransaction(t, a, c, i)
                                showSheet = false
                            }
                        }
                    }
                }
            }
        }
    }
}