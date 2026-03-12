package org.example.controller;

import org.example.entites.ShortUrl;
import org.example.entites.SourceUrl;
import org.example.managers.ShortUrlGeneratorManager;

public class ShortUrlController {
    private final ShortUrlGeneratorManager shortUrlGeneratorManager;

    public ShortUrlController(ShortUrlGeneratorManager shortUrlGeneratorManager) {
        this.shortUrlGeneratorManager = shortUrlGeneratorManager;
    }
    public ShortUrl getShortUrl(SourceUrl sourceUrl) {
        return shortUrlGeneratorManager.generateShortUrl(sourceUrl);
    }

    public String getOriginalUrl(ShortUrl shortUrl) {
        return shortUrlGeneratorManager.getSourceUrl(shortUrl);
    }
}
