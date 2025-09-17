package com.trivago.coroutines

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking
import org.slf4j.LoggerFactory
import kotlin.random.Random

private val logger = LoggerFactory.getLogger("2_Flow_intro")

fun main() = runBlocking {
    logger.info("Start")

    flow {
        while (true) {
            val value = Random.nextInt(10)
            emit(value)
            delay(1000)
            if (value == 3) break
        }
    }
        .map { it * 4 }
        .collect { item -> logger.info("Item: $item") }

    logger.info("Done")
}
