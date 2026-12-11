package com.example.controlefinanceiro.ui

import com.example.controlefinanceiro.data.Expense

sealed interface ExpenseUiState {
    data object Loading : ExpenseUiState
    data object Empty : ExpenseUiState
    data class Success(val expenses: List<Expense>) : ExpenseUiState
    data class Error(val message: String) : ExpenseUiState
}
