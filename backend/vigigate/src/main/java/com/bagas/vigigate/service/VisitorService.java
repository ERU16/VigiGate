package com.bagas.vigigate.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bagas.vigigate.entity.Visitor;
import com.bagas.vigigate.repository.VisitorRepository;


@Service

public class VisitorService {

    @Autowired
    private VisitorRepository repository;

    @Autowired
    private RiskScoringService riskScoringService;

    public List<Visitor> getAllVisitors() {
        return repository.findAll();
    }

    public Visitor getVisitorById(Long id) {
    return repository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Visitor tidak ditemukan"));
    }

    public void deleteVisitor(Long id) {
        repository.deleteById(id);
    }

    public Visitor updateVisitor(
        Long id,
        Visitor visitor) {

    Visitor existing =
            repository.findById(id)
            .orElseThrow();

    existing.setNama(visitor.getNama());
    existing.setNik(visitor.getNik());
    existing.setTujuan(visitor.getTujuan());

    return repository.save(existing);
}

    public Visitor checkoutVisitor(Long id) {

        Visitor visitor =
                repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Visitor tidak ditemukan"));

        visitor.setWaktuKeluar(LocalDateTime.now());

        return repository.save(visitor);
    }

    public List<Visitor> getActiveVisitors() {
       return repository.findByWaktuKeluarIsNull();
    }

    public Visitor registerVisitor(
        String nama,
        String nik,
        String tujuan,
        String fotoPath) {

    Visitor visitor = new Visitor();

    visitor.setNama(nama);
    visitor.setNik(nik);
    visitor.setTujuan(tujuan);

    visitor.setFotoPath(fotoPath);

    visitor.setWaktuMasuk(
            LocalDateTime.now());

    long visitCount =
            repository.countByNik(visitor.getNik());

    Integer additionalScore =
            riskScoringService.calculateScore(
                    (int) visitCount,
                    visitor.getWaktuMasuk());

    int previousScore = 0;

    var lastVisit =
            repository.findTopByNikOrderByWaktuMasukDesc(
                    visitor.getNik());

    if (lastVisit.isPresent()) {
        previousScore =
                lastVisit.get().getRiskScore();
    }

    int finalScore =
            previousScore + additionalScore;
    
    finalScore = Math.min(finalScore, 100);

    visitor.setRiskScore(finalScore);

    visitor.setRiskStatus(
            riskScoringService
                    .calculateStatus(finalScore));

    return repository.save(visitor);
}
}