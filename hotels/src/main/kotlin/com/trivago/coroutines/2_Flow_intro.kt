package com.trivago.coroutines

import org.slf4j.LoggerFactory

private val logger = LoggerFactory.getLogger("2_Flow_intro")

fun main() {
    logger.info("Start")

    val list = listOf(1, 2, 3, 4, 5)

    for (item in list) {
        logger.info("Item: $item")
    }


    logger.info("Done")
}
