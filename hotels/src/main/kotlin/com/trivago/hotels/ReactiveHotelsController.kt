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
    private val reviewsRepository: ReactiveReviewsRepository,
) {

    @GetMapping("/{id}")
    fun getHotel(@PathVariable id: Int): Mono<Hotel> {
        return hotelsRepository.findById(id)
            .switchIfEmpty(Mono.error(hotelNotFoundException(id)))
            .zipWith(reviewsFor(id)) { hotel, reviews ->
                hotel.copy(reviews = reviews)
            }
            .flatMap { hotel ->
                Mono.just(hotel).zipWith(recommendationsFor(hotel)) { h, recommendations ->
                    h.copy(recommendations = recommendations)
                }
            }
    }

    private fun recommendationsFor(hotel: Hotel) = hotelsRepository.findByRatingBetween(
        hotel.rating - 0.1,
        hotel.rating + 0.1
    ).collectList()

    private fun reviewsFor(id: Int): Mono<List<Review>> =
        reviewsRepository.findByHotelId(id).collectList()

    private fun hotelNotFoundException(id: Int): ResponseStatusException =
        ResponseStatusException(NOT_FOUND, "Hotel with id $id not found")
}

// https://projectreactor.io/docs/core/release/reference/apdx-operatorChoice.html
