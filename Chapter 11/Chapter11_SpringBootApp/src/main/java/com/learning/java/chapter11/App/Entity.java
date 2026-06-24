package com.learning.java.chapter11.App;

public class Entity {
    private String entityId;
    private String entityType;
    private String ticker;
    private String countryOfIncorp;

    public Entity(String entityId, String entityType, String ticker, String countryOfIncorp) {
        this.entityId = entityId;
        this.entityType = entityType;
        this.ticker = ticker;
        this.countryOfIncorp = countryOfIncorp;
    }

    // Getters
    public String getEntityId() { return entityId; }
    public String getEntityType() { return entityType; }
    public String getTicker() { return ticker; }
    public String getCountryOfIncorp() { return countryOfIncorp; }

    @Override
    public String toString() {
        return String.format("Entity[id=%s, type=%s, ticker=%s, country=%s]",
                entityId, entityType, ticker, countryOfIncorp);
    }
}
