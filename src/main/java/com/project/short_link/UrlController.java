package com.project.short_link;

import com.project.short_link.dto.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UrlController {

    private final UrlShortenerService service;

    public UrlController(UrlShortenerService service) {
        this.service = service;
    }

    @PostMapping("/shorten")
    public ShortenResponse shorten(
            @Valid @RequestBody ShortenRequest request,
            HttpServletRequest http
    ) {
        ShortUrl shortUrl = service.shorten(request.getUrl());

        String base = http.getRequestURL()
                .toString()
                .replace("/api/shorten", "");

        return new ShortenResponse(
                base + "/api/" + shortUrl.getCode()
        );
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        ShortUrl shortUrl = service.resolve(code);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(shortUrl.getOriginalUrl()))
                .build();
    }
}
