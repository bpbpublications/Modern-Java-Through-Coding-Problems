package com.learning.java.chapter12.core;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Very small in-memory analytics engine.
 * Maintains per-match sliding window of last N balls (configurable).
 */
public class AnalyticsEngine {
    private final Map<String, ArrayDeque<Event>> windows = new ConcurrentHashMap<>();
    private final int windowBalls;

    public AnalyticsEngine(int windowBalls) {
        this.windowBalls = windowBalls;
    }

    public List<Highlight> ingest(Event evt) {
        windows.putIfAbsent(evt.matchId(), new ArrayDeque<>());
        var dq = windows.get(evt.matchId());
        synchronized (dq) {
            dq.addLast(evt);
            if (dq.size() > windowBalls) dq.removeFirst();
        }
        return analyze(evt, dq);
    }

    private List<Highlight> analyze(Event evt, ArrayDeque<Event> window) {
        List<Highlight> out = new ArrayList<>();
        // Simple rules: six, four, wicket, and if in last window > X runs, mark OVERSURGE
        if (evt.runs() >= 6) {
            out.add(new Highlight(evt.matchId(), "SIX", evt.batsman() + " hit a six", evt.over(), evt.ball(), evt.timestamp()));
        } else if (evt.runs() == 4) {
            out.add(new Highlight(evt.matchId(), "FOUR", evt.batsman() + " hits a four", evt.over(), evt.ball(), evt.timestamp()));
        } else if (evt.isWicket()) {
            out.add(new Highlight(evt.matchId(), "WICKET", "Wicket! " + evt.batsman(), evt.over(), evt.ball(), evt.timestamp()));
        }
        // Count runs in window
        int runs = window.stream().mapToInt(Event::runs).sum();
        if (runs >= 12) {
            out.add(new Highlight(evt.matchId(), "OVERSURGE", "High-scoring window: " + runs + " runs", evt.over(), evt.ball(), Instant.now()));
        }
        return out;
    }
}

