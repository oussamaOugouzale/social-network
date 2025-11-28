package com.example.socialnetwork.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class VersioningController {

    @GetMapping("/v1/version")
    public Map<String, String> getVersionV1() {
        return Map.of(
                "message", "Vous utilisez la version 1 (via URL)",
                "technique", "URI Versioning",
                "version", "v1"
        );
    }

    @GetMapping(value = "/version", params = "v=2")
    public Map<String, String> getVersionV2Param() {
        return Map.of(
                "message", "Vous utilisez la version 2 (via Paramètre ?v=2)",
                "technique", "Request Parameter Versioning",
                "version", "v2"
        );
    }

    @GetMapping(value = "/version", headers = "X-API-VERSION=3")
    public Map<String, String> getVersionV3Header() {
        return Map.of(
                "message", "Vous utilisez la version 3 (via Header X-API-VERSION)",
                "technique", "Header Versioning",
                "version", "v3"
        );
    }
}