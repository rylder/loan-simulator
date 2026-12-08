package br.com.techtalk.loansimulator.dto

import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.Size
import java.math.BigDecimal

data class SimulationRequestDto(
    @field:Size(max = 30, message = "nickname must have at most 30 characters")
    val nickname: String? = null,

    @field:DecimalMin(value = "500.00", message = "minimum amount is R$ 500.00")
    val requestedAmount: BigDecimal,

    @field:Min(value = 6, message = "minimum term is 6 months")
    @field:Max(value = 60, message = "maximum term is 60 months")
    val termMonths: Int,
)
