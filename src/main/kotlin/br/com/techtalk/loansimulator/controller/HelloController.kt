package br.com.techtalk.loansimulator.controller

import br.com.techtalk.loansimulator.dto.HelloResponseDto
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import java.time.LocalDateTime

@RestController
class HelloController {

    @GetMapping("/hello")
    fun hello(@RequestParam name: String?): HelloResponseDto =
        HelloResponseDto(
            message = "Hello, ${name ?: "Android team"}! Welcome to the backend 👋",
            timestamp = LocalDateTime.now(),
        )
}
