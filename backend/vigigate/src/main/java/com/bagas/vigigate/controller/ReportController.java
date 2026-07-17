package com.bagas.vigigate.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bagas.vigigate.dto.SummaryResponse;
import com.bagas.vigigate.service.ReportService;

@RestController
public class ReportController {

    @Autowired
    private ReportService service;

    @GetMapping("/api/report/today")
    public SummaryResponse getTodayReport() {

        return service.generateTodaySummary();
    }
}