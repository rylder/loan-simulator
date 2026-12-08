package br.com.techtalk.loansimulator.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.math.BigDecimal
import java.time.Instant

@Entity
@Table(name = "simulation")
class Simulation(
    val nickname: String?,

    @Column(precision = 12, scale = 2)
    val requestedAmount: BigDecimal,

    val termMonths: Int,

    @Column(precision = 8, scale = 6)
    val monthlyRate: BigDecimal,

    @Column(precision = 12, scale = 2)
    val installment: BigDecimal,

    @Column(precision = 14, scale = 2)
    val totalAmount: BigDecimal,

    val createdAt: Instant = Instant.now(),

    @Id
    @GeneratedValue
    var id: Long? = null,
)
