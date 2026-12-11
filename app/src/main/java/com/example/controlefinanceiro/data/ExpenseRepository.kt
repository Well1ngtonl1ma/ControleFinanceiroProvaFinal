package com.example.controlefinanceiro.data

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

class ExpenseRepository(context: Context) {

    private val file = File(context.filesDir, "despesas.json")
    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true
    }

    suspend fun getExpenses(): List<Expense> = withContext(Dispatchers.IO) {
        delay(1000)
        if (!file.exists()) {
            file.writeText(json.encodeToString(MockData.expenses))
        }
        json.decodeFromString<List<Expense>>(file.readText())
    }

    suspend fun saveExpenses(expenses: List<Expense>) = withContext(Dispatchers.IO) {
        file.writeText(json.encodeToString(expenses))
    }
}
