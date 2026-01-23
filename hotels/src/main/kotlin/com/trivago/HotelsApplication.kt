package com.trivago

import org.slf4j.LoggerFactory
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean

@SpringBootApplication
class HotelsApplication {
    private val logger = LoggerFactory.getLogger(HotelsApplication::class.java)

    @Bean
    fun demo() = CommandLineRunner {
        doDemo()
        repeat(20) { println() }
    }

    fun doDemo() {
        logger.info("Start")

        fetchSomething(5)

        logger.info("Done")
    }

    fun fetchSomething(value: Int): Int {
        logger.info("Fetching something: $value")
        Thread.sleep(value * 100L)
        return (value * 10).also {
            logger.info("Done fetching: $it")
        }
    }
}

fun main(args: Array<String>) {
    runApplication<HotelsApplication>(*args)
}
