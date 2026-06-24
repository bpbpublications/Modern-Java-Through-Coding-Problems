package com.learning.java.chapter12.core;

import java.time.Instant;

import com.fasterxml.jackson.annotation.JsonIgnore;

public record Highlight(
    String matchId,
    String type,           // "SIX", "FOUR", "WICKET", "OVERSURGE", ...
    String description,
    int over,
    int ball,
    @JsonIgnore Instant timestamp
) {}

