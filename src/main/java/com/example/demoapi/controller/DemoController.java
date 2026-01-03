package com.example.demoapi.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
public class DemoController {

    @GetMapping("/public/health")
    public String health() {
        return "OK";
    }

    @GetMapping("/secure/user")
    public String userApi(@AuthenticationPrincipal Jwt jwt) {
        StringBuilder sb = new StringBuilder();
        sb.append("Logged in user with email  ")
                .append(jwt.getClaimAsString("email"))
                .append("and their user name is  ")
                .append(jwt.getClaimAsString("username"));
        return sb.toString();
    }
}
