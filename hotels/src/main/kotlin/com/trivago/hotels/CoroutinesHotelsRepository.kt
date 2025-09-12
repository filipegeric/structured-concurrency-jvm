package com.trivago.hotels

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.reactive.asFlow
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.springframework.stereotype.Repository

@Repository
class CoroutinesHotelsRepository(private val actualRepository: ReactiveHotelsRepository) {

    suspend fun findById(id: Int, fail: Boolean = false): Hotel? =
        actualRepository.findById(id, fail).awaitSingleOrNull()

    fun findByRatingBetween(bottom: Double, top: Double): Flow<Hotel> =
        actualRepository.findByRatingBetween(bottom, top).asFlow()
}
