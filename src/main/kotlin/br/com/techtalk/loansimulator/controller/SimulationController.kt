package br.com.techtalk.loansimulator.controller

import br.com.techtalk.loansimulator.dto.LoanConditionsDto
import br.com.techtalk.loansimulator.dto.SimulationRequestDto
import br.com.techtalk.loansimulator.dto.SimulationResponseDto
import br.com.techtalk.loansimulator.service.SimulationService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/simulations")
class SimulationController(
    private val simulationService: SimulationService,
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun simulate(@Valid @RequestBody request: SimulationRequestDto): SimulationResponseDto =
        simulationService.simulate(request)

    @GetMapping("/conditions")
    fun getConditions(): LoanConditionsDto =
        simulationService.getConditions()

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long): SimulationResponseDto =
        simulationService.findById(id)

    @GetMapping
    fun findAll(@RequestParam minTerm: Int?): List<SimulationResponseDto> =
        if (minTerm != null) simulationService.findByMinTerm(minTerm) else simulationService.findLatest()
}
