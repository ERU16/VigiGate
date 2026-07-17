package com.bagas.vigigate.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bagas.vigigate.dto.SummaryResponse;
import com.bagas.vigigate.repository.VisitorRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class ReportService {

    @Autowired
    private VisitorRepository repository;

    public SummaryResponse generateTodaySummary() {

        SummaryResponse response =
                new SummaryResponse();

        LocalDate today = 
                LocalDate.now();
        
        LocalDateTime startOfDay = 
                today.atStartOfDay();
        
        LocalDateTime endOfDay = 
                today.atTime(LocalTime.MAX);

        long total =
                repository.countDistinctNikToday(startOfDay, endOfDay);

        long green =
                repository.countDistinctNikByRiskStatusAndWaktuMasukBetween("GREEN", startOfDay, endOfDay);

        long yellow =
                repository.countDistinctNikByRiskStatusAndWaktuMasukBetween("YELLOW", startOfDay, endOfDay);

        long red =
                repository.countDistinctNikByRiskStatusAndWaktuMasukBetween("RED", startOfDay, endOfDay);

        response.setTotalVisitor(total);
        response.setGreen(green);
        response.setYellow(yellow);
        response.setRed(red);

        response.setSummary(
            "Hari ini terdapat "
            + total
            + " pengunjung. "
            + green
            + " Green, "
            + yellow
            + " Yellow, dan "
            + red
            + " Red."
        );

        return response;
    }
}