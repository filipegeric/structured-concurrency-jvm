package com.trivago.prices

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import kotlin.time.Duration.Companion.seconds
import kotlin.time.toJavaDuration

@Configuration
class PricesConfiguration {

    private val maxDelay = 5.seconds.toJavaDuration()
    private val failureRate = 0.0

    @Bean
    fun providers(): List<PriceProvider> = listOf(
        "booking.com",
        "expedia",
        "agoda",
        "melia",
        "super.com",
        "trip.com",
        "check24",
        "TUI",
    ).map { PriceProvider(it, maxDelay, failureRate) }
}
