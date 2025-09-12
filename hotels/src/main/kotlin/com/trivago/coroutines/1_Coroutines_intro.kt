package com.trivago.coroutines

import org.slf4j.LoggerFactory

private val logger = LoggerFactory.getLogger("1_Coroutines_intro")

fun main() {
    logger.info("Start")

    doSomething(5)

    logger.info("Done")
}


fun doSomething(value: Int) {
    logger.info("Doing something: $value")
}

fun fetchSomething(value: Int): Int {
    logger.info("Fetching something: $value")
    Thread.sleep(2000)
    return value * 10
}
