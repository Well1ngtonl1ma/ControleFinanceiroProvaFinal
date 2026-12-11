package com.example.controlefinanceiro.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.controlefinanceiro.data.Expense
import com.example.controlefinanceiro.data.ExpenseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ExpenseRepository(application)
    private var expenses = listOf<Expense>()

    private val _uiState = MutableStateFlow<ExpenseUiState>(ExpenseUiState.Loading)
    val uiState: StateFlow<ExpenseUiState> = _uiState.asStateFlow()

    init {
        loadExpenses()
    }

    fun loadExpenses() {
        viewModelScope.launch {
            _uiState.value = ExpenseUiState.Loading
            try {
                expenses = repository.getExpenses()
                updateState()
            } catch (e: Exception) {
                _uiState.value = ExpenseUiState.Error("Não foi possível carregar as despesas.")
            }
        }
    }

    fun saveExpense(
        id: Long?,
        title: String,
        category: String,
        amount: Double,
        date: String,
        description: String?
    ) {
        val oldExpense = expenses.find { it.id == id }

        if (oldExpense == null) {
            val newId = (expenses.maxOfOrNull { it.id } ?: 0L) + 1
            expenses = expenses + Expense(newId, title, category, amount, date, description)
        } else {
            val updated = oldExpense.copy(
                title = title,
                category = category,
                amount = amount,
                date = date,
                description = description
            )
            expenses = expenses.map { if (it.id == updated.id) updated else it }
        }
        saveAndUpdate()
    }

    fun markAsPaid(id: Long) {
        expenses = expenses.map { if (it.id == id) it.copy(isPaid = true) else it }
        saveAndUpdate()
    }

    fun deleteExpense(id: Long) {
        expenses = expenses.filter { it.id != id }
        saveAndUpdate()
    }

    private fun saveAndUpdate() {
        updateState()
        viewModelScope.launch {
            try {
                repository.saveExpenses(expenses)
            } catch (e: Exception) {
                _uiState.value = ExpenseUiState.Error("Não foi possível salvar as alterações.")
            }
        }
    }

    private fun updateState() {
        _uiState.value = if (expenses.isEmpty()) {
            ExpenseUiState.Empty
        } else {
            ExpenseUiState.Success(expenses)
        }
    }
}
