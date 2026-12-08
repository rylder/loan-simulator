package br.com.techtalk.loansimulator.service

import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode

@Component
class PriceCalculator {

    fun calculateInstallment(amount: BigDecimal, monthlyRate: BigDecimal, termMonths: Int): BigDecimal {
        if (monthlyRate.signum() == 0) {
            return amount.divide(termMonths.toBigDecimal(), 2, RoundingMode.HALF_EVEN)
        }
        val factor = (BigDecimal.ONE + monthlyRate).pow(termMonths, MathContext.DECIMAL64)
        return (amount * monthlyRate * factor)
            .divide(factor - BigDecimal.ONE, 2, RoundingMode.HALF_EVEN)
    }
}
