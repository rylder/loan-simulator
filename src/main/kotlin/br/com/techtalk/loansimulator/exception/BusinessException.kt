package br.com.techtalk.loansimulator.exception

sealed class BusinessException(override val message: String) : RuntimeException(message)
