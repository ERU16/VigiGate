package com.bagas.vigigate.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import com.bagas.vigigate.entity.Visitor;
import java.time.LocalDateTime;

public interface VisitorRepository
        extends JpaRepository<Visitor, Long> {
    
    long countByNik(String nik);
    @Query(
    value = """
        SELECT COUNT(DISTINCT nik)
        FROM visitor
        WHERE waktu_masuk BETWEEN ?1 AND ?2
    """,
    nativeQuery = true
    )
    long countDistinctNikToday(
        LocalDateTime startDate,
        LocalDateTime endDate
    );

    @Query(
    value = """
        SELECT COUNT(DISTINCT nik)
        FROM visitor
        WHERE risk_status = ?1
          AND waktu_masuk BETWEEN ?2 AND ?3
    """,
    nativeQuery = true
    )
    long countDistinctNikByRiskStatusAndWaktuMasukBetween(
        String riskStatus,
        LocalDateTime start,
        LocalDateTime end);

    List<Visitor> findByWaktuKeluarIsNull();
    
    long countByRiskStatus(String riskStatus);
    Optional<Visitor> findTopByNikOrderByWaktuMasukDesc(String nik);
}