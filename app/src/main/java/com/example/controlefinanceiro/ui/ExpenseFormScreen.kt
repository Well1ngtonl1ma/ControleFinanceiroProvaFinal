@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.controlefinanceiro.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.controlefinanceiro.R
import com.example.controlefinanceiro.data.Expense
import com.example.controlefinanceiro.ui.theme.ControleFinanceiroTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@Composable
fun ExpenseFormScreen(
    expense: Expense?,
    onBack: () -> Unit,
    onSave: (title: String, category: String, amount: Double, date: String, description: String?) -> Unit
) {
    var title by rememberSaveable { mutableStateOf(expense?.title ?: "") }
    var category by rememberSaveable { mutableStateOf(expense?.category ?: "") }
    var amountText by rememberSaveable { mutableStateOf(expense?.amount?.toString() ?: "") }
    var date by rememberSaveable { mutableStateOf(expense?.date ?: today()) }
    var description by rememberSaveable { mutableStateOf(expense?.description ?: "") }
    var showErrors by rememberSaveable { mutableStateOf(false) }

    val amount: Double? = amountText.replace(",", ".").toDoubleOrNull()
    val titleError = showErrors && title.isBlank()
    val amountError = showErrors && (amount == null || amount <= 0.0)
    val dateError = showErrors && date.isBlank()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (expense == null) "Nova Despesa" else "Editar Despesa") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Título *") },
                isError = titleError,
                supportingText = { if (titleError) Text("Informe o título da despesa") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("Categoria") },
                supportingText = { Text("Se ficar vazio, será \"Outros\"") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = amountText,
                onValueChange = { amountText = it },
                label = { Text("Valor (R$) *") },
                isError = amountError,
                supportingText = { if (amountError) Text("Informe um valor maior que zero") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = date,
                onValueChange = { date = it },
                label = { Text("Data *") },
                placeholder = { Text("dd/mm/aaaa") },
                isError = dateError,
                supportingText = { if (dateError) Text("Informe a data") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Descrição (opcional)") },
                minLines = 3,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    showErrors = true
                    if (title.isNotBlank() && amount != null && amount > 0.0 && date.isNotBlank()) {
                        onSave(
                            title.trim(),
                            category.trim().ifBlank { "Outros" },
                            amount,
                            date.trim(),
                            description.trim().ifBlank { null }
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Salvar")
            }
        }
    }
}

private fun today(): String {
    return LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
}

@Preview
@Composable
fun ExpenseFormScreenPreview() {
    ControleFinanceiroTheme {
        ExpenseFormScreen(
            expense = null,
            onBack = {},
            onSave = { _, _, _, _, _ -> }
        )
    }
}
