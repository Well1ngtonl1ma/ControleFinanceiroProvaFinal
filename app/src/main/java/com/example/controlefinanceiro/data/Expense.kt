package com.example.controlefinanceiro.data

import kotlinx.serialization.Serializable

@Serializable
data class Expense(
    val id: Long,
    val title: String,
    val category: String,
    val amount: Double,
    val date: String,
    val description: String? = null,
    val isPaid: Boolean = false
)
