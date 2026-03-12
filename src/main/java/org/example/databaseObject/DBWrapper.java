package org.example.databaseObject;

import org.example.entites.SourceUrl;

import java.util.HashMap;

public class DBWrapper implements URLDataRepository {
    private static HashMap<String, String> dbData = new HashMap<>();
    private static HashMap<Integer, String> domainName = new HashMap<>();

    public DBWrapper() {
        domainName.put(1, "https://google.com/");
        domainName.put(2, "https://amazon.com/");
        domainName.put(3, "https://microsoft.com");
    }

    @Override
    public Boolean saveDataInDB(String sourceUrl, String destinationUrl) {
        dbData.put(destinationUrl, sourceUrl);
        return true;
    }

    @Override
    public String getOriginalUrl(String shortUrl) {
        if (dbData.containsKey(shortUrl)) return dbData.get(shortUrl);
        return null;
    }

    @Override
    public String getDomainNameForClient(int clientId) {
        return domainName.get(clientId);
    }
}
