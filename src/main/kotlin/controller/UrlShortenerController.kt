package main.kotlin.controller

import jakarta.servlet.http.HttpServletResponse
import jakarta.validation.Valid
import main.kotlin.dto.UrlShortenerRequest
import main.kotlin.dto.UrlShortenerResponse
import main.kotlin.model.UrlShortenerMapping
import main.kotlin.service.UrlShortenerService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.crossstore.ChangeSetPersister
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.io.IOException

@RestController
class UrlShortenerController {

    @Autowired
    private lateinit var urlShortenerService: UrlShortenerService

    @PostMapping("/shortenUrl")
    fun shortenUrl(@Valid @RequestBody request: UrlShortenerRequest): ResponseEntity<UrlShortenerResponse> {
        val response = urlShortenerService.shortenUrl(request)
        return ResponseEntity.status(HttpStatus.CREATED).body(response)
    }

    @GetMapping("/{shortUrl}")
    @Throws(IOException::class, ChangeSetPersister.NotFoundException::class)
    fun redirectToOriginalUrl(@PathVariable shortUrl: String, response: HttpServletResponse) {
        val originalUrl = urlShortenerService.getOriginalUrl(shortUrl)
        response.sendRedirect(originalUrl)
    }

    @GetMapping("/urls/{userId}")
    fun getUserUrls(@PathVariable userId: String): ResponseEntity<List<UrlShortenerMapping>> {
        val userUrls = urlShortenerService.getUserUrls(userId)
        return ResponseEntity.ok(userUrls)
    }
}