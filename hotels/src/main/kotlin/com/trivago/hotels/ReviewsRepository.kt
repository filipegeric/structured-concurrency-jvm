package com.trivago.hotels

import org.slf4j.LoggerFactory
import org.springframework.r2dbc.core.DatabaseClient
import org.springframework.stereotype.Repository
import reactor.core.publisher.Flux
import java.time.Duration

private val logger = LoggerFactory.getLogger(ReviewsRepository::class.java)

@Repository
class ReviewsRepository(private val db: DatabaseClient) {
    /**
     * takes around 4 seconds usually
     */
    fun findByHotelId(hotelId: Int): Flux<Review> {
        logger.info("Fetching reviews for hotel with id: $hotelId")
        return db.sql("select * from reviews where hotel_id = :hotelId")
            .bind("hotelId", hotelId)
            .map { row ->
                Review(
                    author = row["author"] as String,
                    comment = row["comment"] as String,
                )
            }
            .all()
            .delaySubscription(Duration.ofSeconds(4))
            .doFinally { logger.info("[${it.name}] Done fetching reviews for hotel with id: $hotelId") }
    }
}
