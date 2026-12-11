package com.example.controlefinanceiro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.controlefinanceiro.data.Expense
import com.example.controlefinanceiro.ui.ExpenseDetailScreen
import com.example.controlefinanceiro.ui.ExpenseFormScreen
import com.example.controlefinanceiro.ui.ExpenseListScreen
import com.example.controlefinanceiro.ui.ExpenseUiState
import com.example.controlefinanceiro.ui.ExpenseViewModel
import com.example.controlefinanceiro.ui.theme.ControleFinanceiroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ControleFinanceiroTheme {
                ControleFinanceiroApp()
            }
        }
    }
}

@Composable
fun ControleFinanceiroApp(viewModel: ExpenseViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val backStack = rememberNavBackStack(ListRoute)

    fun findExpense(id: Long?): Expense? {
        val state = uiState
        if (state is ExpenseUiState.Success) {
            return state.expenses.find { it.id == id }
        }
        return null
    }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<ListRoute> {
                ExpenseListScreen(
                    uiState = uiState,
                    onExpenseClick = { id -> backStack.add(DetailRoute(id)) },
                    onAddClick = { backStack.add(FormRoute()) },
                    onRetryClick = { viewModel.loadExpenses() }
                )
            }
            entry<DetailRoute> { route ->
                ExpenseDetailScreen(
                    expense = findExpense(route.id),
                    onBack = { backStack.removeLastOrNull() },
                    onMarkAsPaid = { viewModel.markAsPaid(route.id) },
                    onEdit = { backStack.add(FormRoute(route.id)) },
                    onDelete = {
                        backStack.removeLastOrNull()
                        viewModel.deleteExpense(route.id)
                    }
                )
            }
            entry<FormRoute> { route ->
                ExpenseFormScreen(
                    expense = findExpense(route.id),
                    onBack = { backStack.removeLastOrNull() },
                    onSave = { title, category, amount, date, description ->
                        viewModel.saveExpense(route.id, title, category, amount, date, description)
                        backStack.removeLastOrNull()
                    }
                )
            }
        }
    )
}
