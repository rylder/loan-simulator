package br.com.techtalk.loansimulator.service

import br.com.techtalk.loansimulator.config.LoanProperties
import br.com.techtalk.loansimulator.dto.SimulationRequestDto
import br.com.techtalk.loansimulator.dto.SimulationResponseDto
import br.com.techtalk.loansimulator.exception.AmountAboveLimitException
import br.com.techtalk.loansimulator.exception.SimulationNotFoundException
import org.springframework.stereotype.Service
import java.time.Instant
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicLong

@Service
class SimulationService(
    private val priceCalculator: PriceCalculator,
    private val loanProperties: LoanProperties,
) {
    private val simulations = CopyOnWriteArrayList<SimulationResponseDto>()
    private val idSequence = AtomicLong(1)

    fun simulate(request: SimulationRequestDto): SimulationResponseDto {
        if (request.requestedAmount > loanProperties.maxAmount) {
            throw AmountAboveLimitException(loanProperties.maxAmount)
        }

        val installment = priceCalculator.calculateInstallment(
            amount = request.requestedAmount,
            monthlyRate = loanProperties.monthlyRate,
            termMonths = request.termMonths,
        )
        val simulation = SimulationResponseDto(
            id = idSequence.getAndIncrement(),
            nickname = request.nickname,
            requestedAmount = request.requestedAmount,
            termMonths = request.termMonths,
            monthlyRate = loanProperties.monthlyRate,
            installment = installment,
            totalAmount = installment * request.termMonths.toBigDecimal(),
            createdAt = Instant.now(),
        )
        simulations.add(simulation)
        return simulation
    }

    fun findById(id: Long): SimulationResponseDto =
        simulations.find { it.id == id } ?: throw SimulationNotFoundException(id)

    fun findLatest(): List<SimulationResponseDto> =
        simulations.sortedByDescending { it.createdAt }.take(10)
}
