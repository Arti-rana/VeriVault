package com.verivault.controller;

import com.verivault.model.CertificateData;
import com.verivault.repository.CertificateRepository;
import com.verivault.service.MerkleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certificates")
@CrossOrigin(origins = "*") // Allows frontend to access this later
public class CertificateController {

    @Autowired
    private CertificateRepository repository;

    @Autowired
    private MerkleService merkleService; // Inject the Service

    // 1. API to Add a New Certificate
    @PostMapping("/add")
    public CertificateData addCertificate(@RequestBody CertificateData cert) {
        // Force status to PENDING
        cert.setStatus("PENDING");
        cert.setIssueDate(java.time.LocalDateTime.now());

        // Save to MongoDB
        return repository.save(cert);
    }

    // 2. API to View All "Pending" Certificates
    @GetMapping("/pending")
    public List<CertificateData> getPendingCertificates() {
        return repository.findByStatus("PENDING");
    }
    // 3. NEW: Trigger Batch Processing
    @PostMapping("/process-batch")
    public String processBatch() {
        return merkleService.generateRootHash();
    }
    // 4. NEW: Verification Endpoint
    @GetMapping("/verify/{id}")
    public CertificateData verifyCertificate(@PathVariable String id) {
        // Try to find the certificate by its MongoDB ID
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found"));
    }

}