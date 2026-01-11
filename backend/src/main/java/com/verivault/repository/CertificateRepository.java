package com.verivault.repository;

import com.verivault.model.CertificateData;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface CertificateRepository extends MongoRepository<CertificateData, String> {

    // Custom query to find all certificates that haven't been processed yet
    List<CertificateData> findByStatus(String status);
}