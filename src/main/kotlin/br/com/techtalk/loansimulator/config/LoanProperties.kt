package br.com.techtalk.loansimulator.config

import org.springframework.boot.context.properties.ConfigurationProperties
import java.math.BigDecimal

@ConfigurationProperties(prefix = "loan")
data class LoanProperties(
    val monthlyRate: BigDecimal,
    val maxAmount: BigDecimal,
)
