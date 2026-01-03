package com.example.security.filter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

import java.util.*;

public class MutableHttpServletRequest extends HttpServletRequestWrapper {

    private Map<String, String> headerMap;

    public MutableHttpServletRequest(HttpServletRequest request) {
        super(request);
        headerMap = new HashMap<>();
    }

    @Override
    public String getHeader(String name) {
        String headerValue = headerMap.get(name);

        if(headerValue != null){
            return headerValue;
        }

        return super.getHeader(name);
    }

    @Override
    public Enumeration<String> getHeaders(String name) {
        List<String> values = Collections.list(super.getHeaders(name));

        if(headerMap.containsKey(name)){
            values.add(headerMap.get(name));
        }
        return Collections.enumeration(values);
    }

    @Override
    public Enumeration<String> getHeaderNames() {
        List<String> names = Collections.list(super.getHeaderNames());

        for (String name: headerMap.keySet()){
            names.add(name);
        }
        return Collections.enumeration(names);
    }


    public void addHeader(String name, String value){
        headerMap.put(name, value);
    }



}
