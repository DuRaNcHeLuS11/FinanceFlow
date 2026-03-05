package com.example.financeflow

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class FinanceViewModel(application: Application) : AndroidViewModel(application) {
    // Инициализация базы данных
    private val db = Room.databaseBuilder(
        application,
        AppDatabase::class.java, "finance-db"
    ).build()

    private val dao = db.transactionDao()

    // Поток данных, который сам обновляет UI при изменениях в базе
    val transactions = dao.getAllTransactions().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addTransaction(title: String, amount: Double, category: String, isIncome: Boolean) {
        viewModelScope.launch {
            val tx = Transaction(
                title = title,
                amount = if (isIncome) amount else -amount,
                category = category,
                timestamp = System.currentTimeMillis(),
                isIncome = isIncome
            )
            dao.insert(tx)
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            dao.delete(transaction)
        }
    }
}