@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.controlefinanceiro.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.controlefinanceiro.R
import com.example.controlefinanceiro.data.Expense
import com.example.controlefinanceiro.data.MockData
import com.example.controlefinanceiro.ui.theme.ControleFinanceiroTheme
import com.example.controlefinanceiro.ui.theme.Green
import com.example.controlefinanceiro.ui.theme.Red

@Composable
fun ExpenseDetailScreen(
    expense: Expense?,
    onBack: () -> Unit,
    onMarkAsPaid: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhes da Despesa") },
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
        if (expense == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Text("Despesa não encontrada.", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    expense.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    formatMoney(expense.amount),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                InfoRow("Categoria", expense.category)
                InfoRow("Data", expense.date)
                InfoRow("Descrição", expense.description ?: "Sem descrição")

                Column {
                    Text("Status", style = MaterialTheme.typography.labelLarge)
                    Text(
                        if (expense.isPaid) "Paga" else "Pendente",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (expense.isPaid) Green else Red
                    )
                }

                Button(
                    onClick = onMarkAsPaid,
                    enabled = !expense.isPaid,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (expense.isPaid) "Despesa já paga" else "Marcar como Paga")
                }
                OutlinedButton(
                    onClick = onEdit,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Editar")
                }
                TextButton(
                    onClick = onDelete,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.textButtonColors(contentColor = Red)
                ) {
                    Text("Excluir")
                }
            }
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelLarge)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}

@Preview
@Composable
fun ExpenseDetailScreenPreview() {
    ControleFinanceiroTheme {
        ExpenseDetailScreen(
            expense = MockData.expenses.first(),
            onBack = {},
            onMarkAsPaid = {},
            onEdit = {},
            onDelete = {}
        )
    }
}
