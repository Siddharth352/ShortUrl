package org.example.databaseObject;

public interface URLDataRepository {
    public Boolean saveDataInDB(String sourceUrl, String destinationUrl);
    public String getOriginalUrl(String shortUrl);
    public String getDomainNameForClient(int clientId);
}
