package com.example.controlefinanceiro.ui

import java.text.NumberFormat
import java.util.Locale

fun formatMoney(value: Double): String {
    return NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR")).format(value)
}
