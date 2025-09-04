package org.example.lowleveldesign.tinyUrl;

import java.util.concurrent.atomic.AtomicLong;

public class TinyUrlService {
    private final UrlRepository urlRepo = new InMemoryUrlRepository();
    private final Base62Encoder encoder = new Base62Encoder();
    private final AtomicLong counter = new AtomicLong(100000L); // seed to avoid very short URLs

    private static final String DOMAIN = "https://tiny.url/";

    public String shortenURL(String longUrl) {
        // Check if already shortened
        String existing = urlRepo.getShortByLong(longUrl);
        if (existing != null) return DOMAIN + existing;

        long id = counter.getAndIncrement();              // Generate unique ID
        String code = encoder.encode(id);                 // Encode it
        urlRepo.save(code, longUrl);                      // Store mapping
        return DOMAIN + code;
    }

    public String getOriginalURL(String shortUrl) {
        String code = shortUrl.replace(DOMAIN, "");
        return urlRepo.getLongByShort(code);
    }
}

