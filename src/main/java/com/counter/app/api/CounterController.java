package com.counter.app.api;

import org.springframework.web.bind.annotation.*;

import com.counter.app.dao.CounterRepository;

@RestController
public class CounterController {

    private final CounterRepository repo;

    public CounterController(CounterRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String viewCount() {
        int count = repo.getCount();
        return "<h1>Total Requests: " + count + "</h1>";
    }

    @PostMapping("/hit")
    public String hit() {
        repo.increment();
        return "Request Count Updated";
    }
}
