package com.trivago.reactive

import org.slf4j.LoggerFactory
import reactor.core.publisher.Flux
import reactor.core.scheduler.Schedulers
import kotlin.time.Duration.Companion.seconds
import kotlin.time.toJavaDuration

private val logger = LoggerFactory.getLogger("2_Flux_intro")

fun main() {
    logger.info("Start")

    Flux.fromIterable(listOf(1, 2, 3, 4, 5))
        .delayElements(1.seconds.toJavaDuration())
        .subscribe { items -> logger.info("Items: $items") }

    Thread.sleep(7000)

    logger.info("Done")
}
