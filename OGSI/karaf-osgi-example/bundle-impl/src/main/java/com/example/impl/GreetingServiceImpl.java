package com.example.impl;

import com.example.service.GreetingService;

public class GreetingServiceImpl implements GreetingService {

    @Override
    public String greet(String name) {
        return "Hola " + name + " desde el bundle-impl!";
    }
}
