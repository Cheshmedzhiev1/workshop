package com.workshop.adapter.in.web;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/api")
public class ApiController {

    @GetMapping
    public Map<String, Object> getApiInfo() {
        Map<String, Object> info = new HashMap<>();
        info.put("appName", "Santa's Workshop API");
        info.put("version", "1.0.0");
        info.put("currentTime", LocalDateTime.now());
        info.put("availableResources", List.of("gifts", "elves", "deliveries"));
        return info;
    }
}