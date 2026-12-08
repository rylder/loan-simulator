package br.com.techtalk.loansimulator.service

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class PriceCalculatorTest {

    private val priceCalculator = PriceCalculator()

    @Test
    fun `should calculate installment using Price amortization`() {
        val installment = priceCalculator.calculateInstallment(
            amount = "10000".toBigDecimal(),
            monthlyRate = "0.0189".toBigDecimal(),
            termMonths = 24,
        )

        assertEquals("522.15".toBigDecimal(), installment)
    }

    @Test
    fun `should split amount evenly when monthly rate is zero`() {
        val installment = priceCalculator.calculateInstallment(
            amount = "5000".toBigDecimal(),
            monthlyRate = "0".toBigDecimal(),
            termMonths = 10,
        )

        assertEquals("500.00".toBigDecimal(), installment)
    }
}
