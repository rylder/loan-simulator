package br.com.techtalk.loansimulator.mapper

import br.com.techtalk.loansimulator.dto.SimulationResponseDto
import br.com.techtalk.loansimulator.entity.Simulation

fun Simulation.toResponseDto() = SimulationResponseDto(
    id = requireNotNull(id),
    nickname = nickname,
    requestedAmount = requestedAmount,
    termMonths = termMonths,
    monthlyRate = monthlyRate,
    installment = installment,
    totalAmount = totalAmount,
    createdAt = createdAt,
)
