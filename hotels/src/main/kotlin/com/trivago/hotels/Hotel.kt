package com.trivago.hotels

data class Hotel(
    val id: Int,
    val name: String,
    val address: String,
    val rating: Double,
    val city: String,
    val reviews: List<Review> = emptyList(),
    val recommendations: List<Hotel> = emptyList()
)

data class Review(val author: String, val comment: String)
