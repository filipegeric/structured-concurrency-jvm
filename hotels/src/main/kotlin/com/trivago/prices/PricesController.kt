package com.trivago.prices

import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

private val logger = LoggerFactory.getLogger(PricesController::class.java)

@RestController
@RequestMapping("/prices")
class PricesController(private val providers: List<PriceProvider>) {

    @GetMapping("/{hotelId}")
    suspend fun fetchPrices(@PathVariable hotelId: Int): Map<String, List<Price>> {
        logger.info("Fetching prices for hotel with id: $hotelId")

        return providers.associate { it.name to it.fetchPrices(hotelId) }
    }
}

// https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/run-interruptible.html
// https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/supervisor-scope.html
// https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/CountDownLatch.html
// https://kotlinlang.org/docs/channels.html
