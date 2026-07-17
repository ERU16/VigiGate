package com.bagas.vigigate.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Visitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nama;

    private String nik;

    private String tujuan;

    private String fotoPath;

    private LocalDateTime waktuMasuk;

    private LocalDateTime waktuKeluar;

    private Integer riskScore;

    private String riskStatus;
}