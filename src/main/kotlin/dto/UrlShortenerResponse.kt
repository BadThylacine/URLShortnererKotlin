package main.kotlin.dto

import java.time.LocalDateTime

data class UrlShortenerResponse(
    val shortUrl: String = "",
    val originalUrl: String = "",
    val expirationTime: LocalDateTime? = null,
    val userId: String = ""
)