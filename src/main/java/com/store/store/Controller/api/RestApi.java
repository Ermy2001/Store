package com.store.store.Controller.api;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * نقطه‌ی ورود API.
 * مسیر پایه: http://localhost:8080/<context>/api
 */
@ApplicationPath("/api")
public class RestApi extends Application {
}