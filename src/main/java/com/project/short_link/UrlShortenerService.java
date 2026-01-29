package com.project.short_link;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;

@Service
public class UrlShortenerService {

    private static final String ALPHABET =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int BASE = ALPHABET.length();
    private static final int CODE_LENGTH = 6;

    private final ShortUrlRepository repository;
    private final SecureRandom random = new SecureRandom();

    public UrlShortenerService(ShortUrlRepository repository) {
        this.repository = repository;
    }

    public ShortUrl shorten(String originalUrl) {
        return repository.findByOriginalUrl(originalUrl)
                .orElseGet(() -> {
                    String code = generateUniqueCode();
                    return repository.save(new ShortUrl(code, originalUrl));
                });
    }

    public ShortUrl resolve(String code) {
        return repository.findByCode(code)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Short URL not found"
                        )
                );
    }

    private String generateUniqueCode() {
        String code;
        do {
            code = randomCode();
        } while (repository.findByCode(code).isPresent());
        return code;
    }

    private String randomCode() {
        char[] buf = new char[CODE_LENGTH];
        for (int i = 0; i < CODE_LENGTH; i++) {
            buf[i] = ALPHABET.charAt(random.nextInt(BASE));
        }
        return new String(buf);
    }
}
