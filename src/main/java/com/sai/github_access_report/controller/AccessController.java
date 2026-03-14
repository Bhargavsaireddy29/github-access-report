package com.sai.github_access_report.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sai.github_access_report.service.AccessService;

@RestController
@RequestMapping("/api")
public class AccessController {

    private final AccessService accessService;

    public AccessController(AccessService accessService) {
        this.accessService = accessService;
    }

    @GetMapping("/access-report")
    public Map<String, List<String>> getAccessReport(
            @RequestParam String username,
            @RequestParam String startDate,
            @RequestParam String endDate) {

        return accessService.generateReport(username, startDate, endDate);
    }
}