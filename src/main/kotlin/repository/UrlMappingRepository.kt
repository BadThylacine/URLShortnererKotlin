package main.kotlin.repository

import main.kotlin.model.UrlShortenerMapping
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface UrlMappingRepository : JpaRepository<UrlShortenerMapping, Int> {

    fun findByShortUrl(shortUrl: String): UrlShortenerMapping

    fun findByUserId(userId: String): List<UrlShortenerMapping>
}
