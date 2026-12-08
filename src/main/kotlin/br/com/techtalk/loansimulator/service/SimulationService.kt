package br.com.techtalk.loansimulator.service

import br.com.techtalk.loansimulator.config.LoanProperties
import br.com.techtalk.loansimulator.dto.LoanConditionsDto
import br.com.techtalk.loansimulator.dto.SimulationRequestDto
import br.com.techtalk.loansimulator.dto.SimulationResponseDto
import br.com.techtalk.loansimulator.entity.Simulation
import br.com.techtalk.loansimulator.exception.AmountAboveLimitException
import br.com.techtalk.loansimulator.exception.SimulationNotFoundException
import br.com.techtalk.loansimulator.mapper.toResponseDto
import br.com.techtalk.loansimulator.repository.SimulationRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class SimulationService(
    private val priceCalculator: PriceCalculator,
    private val loanProperties: LoanProperties,
    private val simulationRepository: SimulationRepository,
) {

    fun getConditions(): LoanConditionsDto =
        LoanConditionsDto(
            monthlyRate = loanProperties.monthlyRate,
            maxAmount = loanProperties.maxAmount,
        )

    @Transactional
    fun simulate(request: SimulationRequestDto): SimulationResponseDto {
        if (request.requestedAmount > loanProperties.maxAmount) {
            throw AmountAboveLimitException(loanProperties.maxAmount)
        }

        val installment = priceCalculator.calculateInstallment(
            amount = request.requestedAmount,
            monthlyRate = loanProperties.monthlyRate,
            termMonths = request.termMonths,
        )
        val simulation = Simulation(
            nickname = request.nickname,
            requestedAmount = request.requestedAmount,
            termMonths = request.termMonths,
            monthlyRate = loanProperties.monthlyRate,
            installment = installment,
            totalAmount = installment * request.termMonths.toBigDecimal(),
        )
        return simulationRepository.save(simulation).toResponseDto()
    }

    @Transactional(readOnly = true)
    fun findById(id: Long): SimulationResponseDto =
        simulationRepository.findByIdOrNull(id)?.toResponseDto() ?: throw SimulationNotFoundException(id)

    @Transactional(readOnly = true)
    fun findLatest(): List<SimulationResponseDto> =
        simulationRepository.findTop10ByOrderByCreatedAtDesc().map { it.toResponseDto() }

    @Transactional(readOnly = true)
    fun findByMinTerm(termMonths: Int): List<SimulationResponseDto> =
        simulationRepository.findByTermMonthsGreaterThanEqualOrderByCreatedAtDesc(termMonths)
            .map { it.toResponseDto() }
}
