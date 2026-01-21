package com.trivago.hotels

import org.springframework.http.HttpStatus.NOT_FOUND
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException
import reactor.core.publisher.Mono

@RestController
@RequestMapping("coroutines/hotels")
class HotelsController(
    private val hotelsRepository: HotelsRepository,
) {

    @GetMapping("/{id}")
    fun getHotel(@PathVariable id: Int): Mono<Hotel> {
        return hotelsRepository.findById(id)
            .switchIfEmpty(Mono.error(hotelNotFoundException(id)))
    }

    private fun hotelNotFoundException(id: Int): ResponseStatusException =
        ResponseStatusException(NOT_FOUND, "Hotel with id $id not found")
}

// https://kotlinlang.org/docs/coroutines-basics.html#structured-concurrency
// https://kotlinlang.org/docs/composing-suspending-functions.html#structured-concurrency-with-async
