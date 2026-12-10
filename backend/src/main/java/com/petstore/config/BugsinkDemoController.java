package com.petstore.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/demo/bugsink")
@ConditionalOnProperty(
        prefix = "petstore.bugsink",
        name = "demo-endpoint-enabled",
        havingValue = "true")
public class BugsinkDemoController {

    @GetMapping("/error")
    public void triggerError() {
        throw new IllegalStateException("Controlled Bugsink integration test");
    }
}
