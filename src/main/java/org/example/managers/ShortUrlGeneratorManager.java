package org.example.managers;

import org.example.databaseObject.DBWrapper;
import org.example.databaseObject.URLDataRepository;
import org.example.entites.ShortUrl;
import org.example.entites.SourceUrl;
import org.example.util.Base64EncodingAlgo;

public class ShortUrlGeneratorManager {
    private URLDataRepository repository;
    public ShortUrlGeneratorManager(URLDataRepository repository) {
        this.repository = repository;
    }

    int counter;
    public ShortUrl generateShortUrl(SourceUrl sourceUrl) {
        // validations
        int counter = getCounter();
        String base64Encoding = Base64EncodingAlgo.convertIntToBase64(counter);
        String domainName = repository.getDomainNameForClient(sourceUrl.clientId);
        ShortUrl shortUrl = new ShortUrl(base64Encoding, domainName);
        if (repository.saveDataInDB(sourceUrl.urlPath, shortUrl.urlPath)) return shortUrl;
        return null;
    }

    public String getSourceUrl(ShortUrl shortUrl) {
        return repository.getOriginalUrl(shortUrl.urlPath);
    }

    public synchronized int getCounter() {
        int val = counter;
        counter += 1;
        return val;
    }
}
