package com.example.SpringBoot_TD;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class GreetingsController {

    private static final String template = "Hello, %s !";
    private final AtomicLong counter = new AtomicLong();

    @GetMapping("/greeting")
    public Greetings greetings(@RequestParam(defaultValue =  "World") String name) {
        return new Greetings(counter.incrementAndGet(), template.formatted(name));
    }
    
    
}
