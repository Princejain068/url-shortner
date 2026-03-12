package com.url.shortner.demo.service;

import com.url.shortner.demo.dto.CreateUrlRequest;
import com.url.shortner.demo.dto.UrlResponse;
import com.url.shortner.demo.model.Url;
import com.url.shortner.demo.repository.UrlRepository;
import com.url.shortner.demo.util.Base62Encoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UrlService {

    private final UrlRepository repository;

    public UrlService(UrlRepository repository) {
        this.repository = repository;
    }

    public UrlResponse createShortUrl(CreateUrlRequest request) {

        Url url = new Url();
        url.setOriginalUrl(request.getUrl());
        url.setCreatedAt(LocalDateTime.now());

        url = repository.save(url);

        String shortCode = Base62Encoder.encode(url.getId());
        url.setShortCode(shortCode);

        repository.save(url);

        return new UrlResponse("http://localhost:8080/api/url/" + shortCode);
    }

    public String getOriginalUrl(String shortCode) {

        Url url = repository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("URL not found"));

        return url.getOriginalUrl();
    }
}
