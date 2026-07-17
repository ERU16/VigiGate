package com.bagas.vigigate.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.bagas.vigigate.entity.Visitor;
import com.bagas.vigigate.service.VisitorService;

import com.bagas.vigigate.service.FileStorageService;

@RestController
@RequestMapping("/api/visitors")
public class VisitorController {

    @Autowired
    private VisitorService service;
    
    @Autowired
    private FileStorageService fileStorageService;  

    @PostMapping("/upload")
    public String uploadPhoto(
            @RequestParam("file")
            MultipartFile file)
            throws IOException {
        System.out.println("Nama file: " + file.getOriginalFilename());
        return fileStorageService.saveFile(file);
    }

    @GetMapping
    public List<Visitor> getAllVisitors() {
        return service.getAllVisitors();
    }

    @GetMapping("/{id}")
    public Visitor getVisitorById(
        @PathVariable Long id) {

        return service.getVisitorById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteVisitor(
        @PathVariable Long id) {

        service.deleteVisitor(id);

        return "Visitor berhasil dihapus";
    }
    @PutMapping("/{id}")
    public Visitor updateVisitor(
        @PathVariable Long id,
        @RequestBody Visitor visitor) {

        return service.updateVisitor(id, visitor);
}

    @PutMapping("/{id}/checkout")
    public Visitor checkoutVisitor(
            @PathVariable Long id) {

        return service.checkoutVisitor(id);
    }

    @GetMapping("/active")
    public List<Visitor> getActiveVisitors() {
        return service.getActiveVisitors();
    }

    @PostMapping
    public Visitor registerVisitor(

        @RequestParam String nama,

        @RequestParam String nik,

        @RequestParam String tujuan,

        @RequestParam("foto")
        MultipartFile foto)

        throws IOException {

    String fileName =
            fileStorageService
                    .saveFile(foto);

    return service.registerVisitor(
            nama,
            nik,
            tujuan,
            fileName);
    }
}