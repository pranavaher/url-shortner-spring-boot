package com.pranav.spring_boot_url_shortner.domain.services;

import com.pranav.spring_boot_url_shortner.domain.entities.ShortUrl;
import com.pranav.spring_boot_url_shortner.domain.repositories.ShortUrlRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShortUrlService {
    private final ShortUrlRepository shortUrlRepository;

    public ShortUrlService(ShortUrlRepository shortUrlRepository) {
        this.shortUrlRepository = shortUrlRepository;
    }

    public List<ShortUrl> findPublicShortUrls() {
        return shortUrlRepository.findPublicShortUrls();
    }
}
