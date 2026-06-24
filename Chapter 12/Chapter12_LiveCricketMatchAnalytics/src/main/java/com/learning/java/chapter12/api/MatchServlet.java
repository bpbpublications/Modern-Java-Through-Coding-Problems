package com.learning.java.chapter12.api;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.learning.java.chapter12.core.AnalyticsEngine;
import com.learning.java.chapter12.core.Event;
import com.learning.java.chapter12.core.Highlight;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Simple servlet exposing:
 *  POST /ingest/event  -> accepts JSON Event
 *  GET /match/{id}/highlights
 *  GET /health
 */
@WebServlet(urlPatterns = {"/ingest/event", "/match/*/highlights", "/health"})
public class MatchServlet extends HttpServlet {
    private static final ObjectMapper    objMapper = new ObjectMapper().registerModule(new JavaTimeModule());;
    private static final AnalyticsEngine engine = new AnalyticsEngine(6);
    private static final List<Highlight> recentHighlights = new CopyOnWriteArrayList<>();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    	String uri = req.getRequestURI();
    	System.out.println("Inside doPost Method "+ uri);
    	if (uri.endsWith("/ingest/event")) {
            Event event = objMapper.readValue(req.getInputStream(), Event.class);
            List<Highlight> h = engine.ingest(event);
            recentHighlights.addAll(h);
            resp.setStatus(HttpServletResponse.SC_ACCEPTED);
            objMapper.writeValue(resp.getWriter(), Map.of("accepted", true, "highlights", h));
        } else {
            resp.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String uri = req.getRequestURI();
        System.out.println("Inside doGet Method "+ uri);
        if (uri.equals("/health")) {
            resp.setContentType("application/json");
            List<String> matchIds = recentHighlights.stream()
                    .map(Highlight::matchId)
                    .distinct()
                    .toList();
            
            Map<String, Object> healthInfo = Map.of(
                    "recentHighlights", recentHighlights.size(),
                    "activeMatchIds", matchIds,
                    "appVersion", "2.0.0",
                    "timestamp", System.currentTimeMillis()
                );
            objMapper.writeValue(resp.getWriter(), healthInfo);
            return;
        }
        if (uri.contains("/highlights")) {
            // URL pattern: /match/{id}/highlights
            String[] parts = uri.split("/");
            if (parts.length >= 3) {
                String matchId = parts[2];
                resp.setContentType("application/json");
                recentHighlights.forEach(h -> System.out.println("HIGHLIGHT => " + h));
                objMapper.writeValue(resp.getWriter(), recentHighlights.stream().filter(h -> h.matchId().equals(matchId)).limit(20).toList());
                return;
            }
        }
        resp.sendError(HttpServletResponse.SC_NOT_FOUND);
    }
}

