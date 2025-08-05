
package main.kotlin.dto

import jakarta.validation.constraints.Pattern

data class UrlShortenerRequest(
        @field:Pattern(regexp = "^https?://.*", message = "URL must start with http:// or https://")
    val originalUrl: String = "",

val userId: String = ""
        )