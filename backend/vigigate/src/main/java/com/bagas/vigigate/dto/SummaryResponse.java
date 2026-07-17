package com.bagas.vigigate.dto;

import lombok.Data;

@Data
public class SummaryResponse {

    private long totalVisitor;

    private long green;

    private long yellow;

    private long red;

    private String summary;
}