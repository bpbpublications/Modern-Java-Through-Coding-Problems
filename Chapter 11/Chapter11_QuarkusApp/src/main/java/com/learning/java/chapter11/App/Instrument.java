package com.learning.java.chapter11.App;

public class Instrument {
    private String instrumentId;
    private String instrumentType;
    private String instrumentSubType;
    private String issuerEntity;

    public Instrument(String instrumentId, String instrumentType, String instrumentSubType, String issuerEntity) {
        this.instrumentId = instrumentId;
        this.instrumentType = instrumentType;
        this.instrumentSubType = instrumentSubType;
        this.issuerEntity = issuerEntity;
    }

    @Override
    public String toString() {
        return String.format(
            "Instrument[id=%s, type=%s, subType=%s, issuer=%s]",
            instrumentId, instrumentType, instrumentSubType, issuerEntity
        );
    }
}

