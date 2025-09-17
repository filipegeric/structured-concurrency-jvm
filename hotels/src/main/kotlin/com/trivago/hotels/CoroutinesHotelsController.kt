package com.trivago.hotels

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.reactive.asFlow
import org.springframework.http.HttpStatus.NOT_FOUND
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("coroutines/hotels")
class CoroutinesHotelsController(
    private val hotelsRepository: CoroutinesHotelsRepository,
    private val reviewsRepository: ReactiveReviewsRepository,
) {

    @GetMapping("/{id}")
    suspend fun getHotel(@PathVariable id: Int): Hotel = coroutineScope {
        val hotelDeferred = async {
            hotelsRepository.findById(id) ?: throw hotelNotFoundException(id)
        }
        val reviewsDeferred = async { fetchReviewsFor(id) }

        val hotel = hotelDeferred.await()
        val recommendations = fetchRecommendationsFor(hotel)

        hotel.copy(reviews = reviewsDeferred.await(), recommendations = recommendations)
    }

    private suspend fun fetchReviewsFor(hotelId: Int) =
        reviewsRepository.findByHotelId(hotelId).asFlow().toList()

    private suspend fun fetchRecommendationsFor(hotel: Hotel) =
        hotelsRepository.findByRatingBetween(hotel.rating - 0.1, hotel.rating + 0.1).toList()

    private fun hotelNotFoundException(id: Int): ResponseStatusException =
        ResponseStatusException(NOT_FOUND, "Hotel with id $id not found")
}

// https://kotlinlang.org/docs/coroutines-basics.html#structured-concurrency
// https://kotlinlang.org/docs/composing-suspending-functions.html#structured-concurrency-with-async
