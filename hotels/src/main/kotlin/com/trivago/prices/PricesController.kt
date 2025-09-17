package com.trivago.prices

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.launch
import kotlinx.coroutines.runInterruptible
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

        val scope = CoroutineScope(SupervisorJob().plus(Dispatchers.IO))

        val channel = Channel<Pair<String, List<Price>>>(providers.size)
        val result = mutableMapOf<String, List<Price>>()

        for (provider in providers) {
            scope.launch {
                val prices = fetchPricesFrom(provider, hotelId)
                channel.send(provider.name to prices)
            }
        }

        repeat(3) {
            val (name, prices) = channel.receive()
            result[name] = prices
        }

        scope.cancel()
        channel.close()

        return result
    }

    private suspend fun fetchPricesFrom(provider: PriceProvider, hotelId: Int) = runInterruptible {
        provider.fetchPrices(hotelId)
    }
}

// https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/run-interruptible.html
// https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/supervisor-scope.html
// https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/CountDownLatch.html
// https://kotlinlang.org/docs/channels.html
