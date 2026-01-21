package com.trivago.hotels

import org.slf4j.LoggerFactory
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository
import reactor.core.publisher.Flux
import reactor.core.publisher.Mono
import java.time.Duration

private val logger = LoggerFactory.getLogger(HotelsRepository::class.java)

@Repository
class HotelsRepository(private val db: DatabaseClient) {

    /**
     * takes around 2 seconds usually
     */
    fun findById(id: Int, fail: Boolean = false): Mono<Hotel> {
        logger.info("Fetching hotel with id: $id")
        return db
            .sql("select * from hotels where id = :id")
            .bind("id", id)
            .fetch()
            .one()
            .map(::hotelOf)
            .delayElement(Duration.ofSeconds(2))
            .flatMap { hotel -> failIfNeeded(fail, hotel) }
            .doFinally { logger.info("[${it.name}] Done fetching hotel with id: $id") }
    }

    /**
     * takes around 2 seconds usually
     */
    fun findByRatingBetween(bottom: Double, top: Double): Flux<Hotel> {
        logger.info("Fetching hotels with rating between: $bottom and $top")
        return db
            .sql("select * from hotels where rating between :bottom and :top")
            .bind("bottom", bottom)
            .bind("top", top)
            .fetch()
            .all()
            .map(::hotelOf)
            .delaySubscription(Duration.ofSeconds(2))
            .doFinally { logger.info("[${it.name}] Done fetching hotels with rating between: $bottom and $top") }
    }
}

private fun failIfNeeded(fail: Boolean, hotel: Hotel): Mono<Hotel> {
    if (!fail) return Mono.just(hotel)
    return Mono.delay(Duration.ofSeconds(1))
        .flatMap { Mono.error(RuntimeException("Simulated failure")) }
}

private fun hotelOf(row: Map<String, Any>): Hotel = Hotel(
    id = row["id"] as Int,
    name = row["name"] as String,
    address = row["address"] as String,
    rating = row["rating"] as Double,
    city = row["city"] as String,
)
