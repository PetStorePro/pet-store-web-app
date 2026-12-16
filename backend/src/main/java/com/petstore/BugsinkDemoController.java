package com.petstore;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class BugsinkDemoController {
    @GetMapping("/demo/bugsink/error")
    public String fail() {
        throw new IllegalStateException("Controlled Bugsink integration test");
    }
}
