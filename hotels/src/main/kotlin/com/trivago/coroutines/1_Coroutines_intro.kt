package com.trivago.coroutines

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.slf4j.LoggerFactory

private val logger = LoggerFactory.getLogger("1_Coroutines_intro")

fun main() = runBlocking {
    logger.info("Start")

    val job1 = launch(Dispatchers.IO) {
        fetchSomething(5)
    }

    val job2 = launch(Dispatchers.IO) {
        fetchSomething(5)
    }

    job1.join()
    job2.join()

    logger.info("Done")
}

fun fetchSomething(value: Int): Int {
    logger.info("Fetching something: $value")
    Thread.sleep(2000)
    return value * 10
}
