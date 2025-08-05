package main.kotlin.service

import main.kotlin.dto.UrlShortenerRequest
import main.kotlin.dto.UrlShortenerResponse
import main.kotlin.model.UrlShortenerMapping
import main.kotlin.repository.UrlMappingRepository
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.data.crossstore.ChangeSetPersister
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.security.SecureRandom
import java.time.LocalDateTime
import java.util.*

@Service
@Transactional
class UrlShortenerService {

    companion object {
        private const val ALPHABET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
        private const val SHORT_CODE_LENGTH = 6
        private val random = SecureRandom()
    }

    @Autowired
    private lateinit var repository: UrlMappingRepository

    @Value("\${app.base-url:http://localhost:8080}")
    private lateinit var baseUrl: String

    fun shortenUrl(request: UrlShortenerRequest): UrlShortenerResponse {
        // Generate short alias and build full short URL
        val shortAlias = generateUniqueShortAlias()
        val expirationHours = 24
        val expiresAt = LocalDateTime.now().plusHours(expirationHours.toLong())

        val mapping = UrlShortenerMapping(shortAlias, request.originalUrl, request.userId, expiresAt)
        repository.save(mapping)

        return createResponse(mapping)
    }

    @Throws(ChangeSetPersister.NotFoundException::class)
    fun getOriginalUrl(shortAlias: String): String {
        val mapping = repository.findByShortUrl(shortAlias)

        return mapping.originalUrl
    }

    fun getUserUrls(userId: String): List<UrlShortenerMapping> {
        return repository.findByUserId(userId)
    }

    private fun generateUniqueShortAlias(): String {
        val shortAlias = generateRandomString(SHORT_CODE_LENGTH)
        return Base64.getEncoder().encodeToString(shortAlias.toByteArray())
    }

    private fun generateRandomString(length: Int): String {
        return buildString(length) {
            repeat(length) {
                append(ALPHABET[random.nextInt(ALPHABET.length)])
            }
        }
    }

    private fun createResponse(mapping: UrlShortenerMapping): UrlShortenerResponse {
        return UrlShortenerResponse(
                mapping.shortUrl,
                mapping.originalUrl,
                mapping.expirationTime,
                mapping.userId
        )
    }
}