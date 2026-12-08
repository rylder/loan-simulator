package br.com.techtalk.loansimulator.repository

import br.com.techtalk.loansimulator.entity.Simulation
import org.springframework.data.jpa.repository.JpaRepository

interface SimulationRepository : JpaRepository<Simulation, Long> {

    fun findTop10ByOrderByCreatedAtDesc(): List<Simulation>

    fun findByTermMonthsGreaterThanEqualOrderByCreatedAtDesc(termMonths: Int): List<Simulation>
}
