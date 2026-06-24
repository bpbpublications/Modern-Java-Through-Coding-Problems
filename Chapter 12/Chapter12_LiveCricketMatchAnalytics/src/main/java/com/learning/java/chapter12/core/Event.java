package com.learning.java.chapter12.core;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;
import java.util.Objects;

/**
 * Immutable event representing a single ball delivered in a T20 match.
 * JSON mapping expects "timestamp" as an ISO-8601 string, e.g. "2025-07-12T15:23:10Z".
 */
public record Event(
        String matchId,
        int over,
        int ball,
        String batsman,
        String bowler,
        int runs,
        boolean isWicket,
        boolean isBoundary,
        Instant timestamp
) {
    @JsonCreator
    public static Event create(
            @JsonProperty("matchId") String matchId,
            @JsonProperty("over") int over,
            @JsonProperty("ball") int ball,
            @JsonProperty("batsman") String batsman,
            @JsonProperty("bowler") String bowler,
            @JsonProperty("runs") int runs,
            @JsonProperty("isWicket") boolean isWicket,
            @JsonProperty("isBoundary") boolean isBoundary,
            @JsonProperty("timestamp") String timestampStr
    ) {
        Instant ts;
        if (timestampStr == null || timestampStr.isBlank()) {
            ts = Instant.now();
        } else {
            try {
                ts = Instant.parse(timestampStr);
            } catch (Exception e) {
                throw new IllegalArgumentException("Invalid timestamp format: " + timestampStr, e);
            }
        }

        // Basic null-safety for strings
        Objects.requireNonNull(matchId, "matchId must not be null");
        batsman = batsman == null ? "" : batsman;
        bowler = bowler == null ? "" : bowler;

        return new Event(matchId, over, ball, batsman, bowler, runs, isWicket, isBoundary, ts);
    }
}

