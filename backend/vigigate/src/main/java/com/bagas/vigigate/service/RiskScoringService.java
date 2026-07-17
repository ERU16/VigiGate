package com.bagas.vigigate.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

@Service
public class RiskScoringService {

    public Integer calculateScore(
            Integer visitCount,
            LocalDateTime visitTime) {

        int hour = visitTime.getHour();

        if (visitCount > 7 || hour >= 22 || hour < 6) {
            return 20;
        }

        if (visitCount >= 4 || hour >= 17) {
            return 5;
        }

        return 5;
    }

    public String calculateStatus(Integer score) {

        if (score >= 70) {
            return "RED";
        }

        if (score >= 40) {
            return "YELLOW";
        }

        return "GREEN";
    }
}