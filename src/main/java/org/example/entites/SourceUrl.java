package org.example.entites;

public class SourceUrl {
    public String urlPath;
    public int clientId;
    public int ttl;

    public SourceUrl(String urlPath, int clientId, int ttl) {
        this.urlPath = urlPath;
        this.clientId = clientId;
        this.ttl = ttl;
    }
}
