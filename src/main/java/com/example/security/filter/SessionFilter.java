package com.example.security.filter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class SessionFilter extends OncePerRequestFilter {

    private String EXCLUDED_PATH = "/public";

    private List<String> SECURED_PATH = List.of("/secure");

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        Cookie[] cookies = request.getCookies();
        Cookie tokenCookie = getCookie(cookies, "host.id");
        MutableHttpServletRequest wrapper = new MutableHttpServletRequest(request);

        String path = request.getServletPath();

        if(isValidCookie(tokenCookie) && isSecuredPath(path)){
            String token = tokenCookie.getValue();
            wrapper.addHeader("Authorization", "Bearer "+ token);
        }

        filterChain.doFilter(wrapper,response);

        if(response.getStatus() == 401){
            handleAuthenticationFailure(response, tokenCookie);
        }

    }

    private Cookie getCookie(Cookie[] cookies, String cookieName){
        if(cookies == null){
            return null;
        }

        return Arrays.stream(cookies).filter(cookie -> cookie.getName().equals(cookieName))
                .findFirst().orElse(null);
    }

    private boolean isValidCookie(Cookie cookie){
        return cookie !=null && cookie.getValue() != null && !cookie.getValue().isBlank();
    }

    private boolean isSecuredPath(String path){
        if(EXCLUDED_PATH.equals(path)){
            return false;
        }
        return SECURED_PATH.stream().anyMatch(securedPath -> path.startsWith(securedPath));
    }

    private static void handleAuthenticationFailure(HttpServletResponse response, Cookie cookie) throws IOException {
        if(cookie != null){
            cookie = new Cookie("host.id", "");
        }

        cookie.setMaxAge(0);
        cookie.setPath("/");
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        response.addCookie(cookie);
        response.sendRedirect("/");
    }

}
