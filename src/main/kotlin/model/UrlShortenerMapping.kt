package main.kotlin.model

import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.time.LocalDateTime

@Entity
class UrlShortenerMapping(
        @Column(nullable = false, name = "short_url")
        @field:NotBlank
                @field:Size(max = 50)
    var shortUrl: String = "",

@Column(nullable = false, name = "original_url")
@field:NotBlank
var originalUrl: String = "",

@Column(nullable = false, length = 100)
@field:NotBlank
var userId: String = "",

@Column(nullable = false, name = "expiration_time")
var expirationTime: LocalDateTime? = null
        ) {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
var id: Int = 0

// Default constructor for JPA
constructor() : this("", "", "", null)

@PrePersist
protected fun onCreate() {
    if (expirationTime == null) {
        expirationTime = LocalDateTime.now().plusHours(24)
    }
}
}