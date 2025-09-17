package com.trivago.reactive

import org.slf4j.LoggerFactory
import reactor.core.publisher.Mono
import kotlin.time.Duration.Companion.seconds
import kotlin.time.toJavaDuration

private val logger = LoggerFactory.getLogger("1_Mono_intro")

fun main() {
    logger.info("Start")

    Mono.just("Hello World")
        .map { greeting -> greeting.uppercase() }
        .flatMap { greeting -> Mono.just(greeting.length) }
        .delaySubscription(2.seconds.toJavaDuration())
        .subscribe { message -> logger.info(message.toString()) }

    Thread.sleep(3000)

    logger.info("Done")
}
