package com.finance.finance_api.dto;

import java.math.BigDecimal;

public record TransactionSummaryDTO(
        BigDecimal totalIncome,
        BigDecimal totalExpense,
        BigDecimal balance) {
}
