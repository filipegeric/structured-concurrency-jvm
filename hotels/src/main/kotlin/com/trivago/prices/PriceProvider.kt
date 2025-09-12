package com.trivago.prices

import org.slf4j.LoggerFactory
import java.time.Duration
import kotlin.random.Random

class PriceProvider(
    val name: String,
    private val maxDelay: Duration,
    private val failureRate: Double = 0.0,
) {
    private val logger = LoggerFactory.getLogger("PriceProvider-$name")

    fun fetchPrices(hotelId: Int): List<Price> {
        logger.info("Fetching prices for hotel with id: $hotelId")
        Thread.sleep(Random.nextLong(maxDelay.toMillis()))

        if (failureRate > 0 && Random.nextDouble(0.0, 1.0) <= failureRate) {
            logger.info("Something went wrong fetching prices from $name")
            throw RuntimeException("Something went wrong fetching prices from $name")
        }

        val numPrices = Random.nextInt(MIN_PRICES, MAX_PRICES + 1)
        return List(numPrices) { Price(Random.nextInt(MIN_PRICE, MAX_PRICE), randomDescription()) }
            .also { logger.info("Done fetching prices for hotel with id: $hotelId") }
    }
}

private fun randomDescription(): String =
    listOf(
        "single room",
        "double room",
        "triple room",
        "four room",
        "queen room",
        "king room",
        "executive room",
        "luxury room",
    ).random()

private const val MIN_PRICES = 1
private const val MAX_PRICES = 4
private const val MIN_PRICE = 100
private const val MAX_PRICE = 300
