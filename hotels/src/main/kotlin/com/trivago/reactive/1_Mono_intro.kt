package com.trivago.reactive

import org.slf4j.LoggerFactory

private val logger = LoggerFactory.getLogger("1_Mono_intro")

fun main() {
    logger.info("Start")
    val greeting = "Hello World"
    val uppercaseGreeting = greeting.uppercase()

    logger.info(uppercaseGreeting)

    logger.info("Done")
}
