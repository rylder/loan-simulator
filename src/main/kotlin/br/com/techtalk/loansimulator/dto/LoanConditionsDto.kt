package br.com.techtalk.loansimulator.dto

import java.math.BigDecimal

data class LoanConditionsDto(
    val monthlyRate: BigDecimal,
    val maxAmount: BigDecimal,
)
