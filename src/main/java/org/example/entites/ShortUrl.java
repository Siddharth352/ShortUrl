package org.example.entites;

public class ShortUrl {
    public String urlPath;

    public ShortUrl(String base64encoding, String domainName) {
        urlPath = domainName + base64encoding;
    }
}
