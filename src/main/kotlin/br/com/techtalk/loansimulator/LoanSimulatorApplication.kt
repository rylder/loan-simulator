package br.com.techtalk.loansimulator

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationPropertiesScan
import org.springframework.boot.runApplication

@SpringBootApplication
@ConfigurationPropertiesScan
class LoanSimulatorApplication

fun main(args: Array<String>) {
    runApplication<LoanSimulatorApplication>(*args)
}
