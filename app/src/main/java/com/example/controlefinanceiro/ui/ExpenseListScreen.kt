@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.controlefinanceiro.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.controlefinanceiro.R
import com.example.controlefinanceiro.data.Expense
import com.example.controlefinanceiro.data.MockData
import com.example.controlefinanceiro.ui.theme.ControleFinanceiroTheme
import com.example.controlefinanceiro.ui.theme.Green
import com.example.controlefinanceiro.ui.theme.Red

@Composable
fun ExpenseListScreen(
    uiState: ExpenseUiState,
    onExpenseClick: (Long) -> Unit,
    onAddClick: () -> Unit,
    onRetryClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Minhas Despesas") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddClick) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = "Adicionar despesa"
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (uiState) {
                is ExpenseUiState.Loading -> LoadingContent()
                is ExpenseUiState.Empty -> EmptyContent()
                is ExpenseUiState.Error -> ErrorContent(uiState.message, onRetryClick)
                is ExpenseUiState.Success -> ExpenseList(uiState.expenses, onExpenseClick)
            }
        }
    }
}

@Composable
fun ExpenseList(expenses: List<Expense>, onExpenseClick: (Long) -> Unit) {
    val total = expenses.sumOf { it.amount }
    val pending = expenses.filter { !it.isPaid }.sumOf { it.amount }

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, top = 8.dp, end = 16.dp, bottom = 88.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            SummaryCard(total, pending)
        }
        items(expenses, key = { it.id }) { expense ->
            ExpenseItem(expense, onClick = { onExpenseClick(expense.id) })
        }
    }
}

@Composable
fun SummaryCard(total: Double, pending: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Total de despesas", style = MaterialTheme.typography.labelLarge)
            Text(
                formatMoney(total),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "Falta pagar: ${formatMoney(pending)}",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun ExpenseItem(expense: Expense, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    expense.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "${expense.category} • ${expense.date}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    if (expense.isPaid) "Paga" else "Pendente",
                    style = MaterialTheme.typography.labelLarge,
                    color = if (expense.isPaid) Green else Red
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                formatMoney(expense.amount),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun LoadingContent() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CircularProgressIndicator()
        Spacer(modifier = Modifier.height(16.dp))
        Text("Carregando despesas...", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun EmptyContent() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "Nenhuma despesa cadastrada",
            style = MaterialTheme.typography.titleLarge,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            "Toque no botão + para adicionar a primeira.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun ErrorContent(message: String, onRetryClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            message,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.error,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetryClick) {
            Text("Tentar novamente")
        }
    }
}

@Preview
@Composable
fun ExpenseListScreenPreview() {
    ControleFinanceiroTheme {
        ExpenseListScreen(
            uiState = ExpenseUiState.Success(MockData.expenses),
            onExpenseClick = {},
            onAddClick = {},
            onRetryClick = {}
        )
    }
}
