package com.project.short_link;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ShortUrlRepository extends JpaRepository<ShortUrl, Long> {
    Optional<ShortUrl> findByCode(String code);
    Optional<ShortUrl> findByOriginalUrl(String originalUrl);
}
