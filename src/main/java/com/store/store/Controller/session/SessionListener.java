package com.store.store.Controller.session;

import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

public class SessionListener implements HttpSessionListener {

    private static int visited;
    private static int online;

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        visited ++;
        online ++;
        System.out.printf("Session created : {Online: %s}, {Visited: %s}%n", visited, online);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        online --;
        System.out.printf("Session Destroyed : {Online: %s}, {Visited: %s}%n\", visited, online");
    }
}
