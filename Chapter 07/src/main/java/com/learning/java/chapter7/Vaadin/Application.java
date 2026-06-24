package com.learning.java.chapter7.Vaadin;



import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.server.PWA;
import com.vaadin.flow.server.VaadinServlet;
import jakarta.servlet.annotation.WebServlet;

@PWA(name = "Fitness Tracker", shortName = "Fitness")
public class Application implements AppShellConfigurator {

    @WebServlet(urlPatterns = "/*", name = "MainServlet", asyncSupported = true)
    public static class MainServlet extends VaadinServlet {
    }
}
