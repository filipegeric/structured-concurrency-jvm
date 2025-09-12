package com.trivago

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class HotelsApplication

fun main(args: Array<String>) {
	runApplication<HotelsApplication>(*args)
}
