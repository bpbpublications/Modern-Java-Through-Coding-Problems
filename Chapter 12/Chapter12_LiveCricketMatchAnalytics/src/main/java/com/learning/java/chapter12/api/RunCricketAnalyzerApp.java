package com.learning.java.chapter12.api;


import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;

import com.learning.java.chapter12.util.Config;

public class RunCricketAnalyzerApp {
    public static void main(String[] args) throws Exception {
        Config cfg = new Config();
        int port = Integer.parseInt(cfg.get("server.port", "8080"));
        Server server = new Server(port);

        ServletContextHandler handler = new ServletContextHandler(ServletContextHandler.SESSIONS);
        handler.setContextPath("/");
        handler.addServlet(MatchServlet.class, "/*");

        server.setHandler(handler);
        server.start();
        System.out.printf("**** Live T20 Cricket Match Analytics Started on port %d ****%n", port);
        server.join();
    }
}

