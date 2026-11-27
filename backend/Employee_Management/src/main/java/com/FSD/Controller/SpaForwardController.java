package com.FSD.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Forwards Angular client-side routes to index.html when frontend and backend
 * are served together as a single Spring Boot application.
 */
@Controller
public class SpaForwardController {

    @GetMapping({
        "/auth",
        "/auth/**",
        "/admin",
        "/admin/**",
        "/departments",
        "/departments/**",
        "/my-profile",
        "/my-profile/**"
    })
    public String forwardSpaRoutes() {
        return "forward:/index.html";
    }
}
