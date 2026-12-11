package com.example.controlefinanceiro.data

object MockData {

    val expenses = listOf(
        Expense(1, "Aluguel", "Moradia", 1200.00, "05/12/2026", "Aluguel do apartamento referente a dezembro.", false),
        Expense(2, "Supermercado", "Alimentação", 450.75, "07/12/2026", "Compras do mês.", true),
        Expense(3, "Conta de Luz", "Contas da Casa", 180.40, "10/12/2026", null, false),
        Expense(4, "Internet", "Contas da Casa", 99.90, "12/12/2026", "Plano de fibra de 300 MB.", true),
        Expense(5, "Academia", "Saúde", 89.90, "15/12/2026", null, false)
    )
}
