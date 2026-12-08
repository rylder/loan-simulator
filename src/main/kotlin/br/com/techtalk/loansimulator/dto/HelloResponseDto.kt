package br.com.techtalk.loansimulator.dto

import java.time.LocalDateTime

data class HelloResponseDto(
    val message: String,
    val timestamp: LocalDateTime,
)
