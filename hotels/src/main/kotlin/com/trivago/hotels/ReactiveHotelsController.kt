package com.trivago.hotels

import org.springframework.http.HttpStatus.NOT_FOUND
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException
import reactor.core.publisher.Mono

@RestController
@RequestMapping("/hotels")
class ReactiveHotelsController(
    private val hotelsRepository: ReactiveHotelsRepository,
) {

    @GetMapping("/{id}")
    fun getHotel(@PathVariable id: Int): Mono<Hotel> {
        return hotelsRepository.findById(id)
            .switchIfEmpty(Mono.error(hotelNotFoundException(id)))
    }

    private fun hotelNotFoundException(id: Int): ResponseStatusException =
        ResponseStatusException(NOT_FOUND, "Hotel with id $id not found")
}

// https://projectreactor.io/docs/core/release/reference/apdx-operatorChoice.html
