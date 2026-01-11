package com.verivault.service;

import com.verivault.core.HashUtil;
import com.verivault.core.MerkleTree;
import com.verivault.model.CertificateData;
import com.verivault.repository.CertificateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MerkleService {

    @Autowired
    private CertificateRepository repository;
    @Autowired
    private BlockchainService blockchainService; // Inject this

    // This function takes all pending certificates and "seals" them into a Merkle Tree
    public String generateRootHash() {
        // 1. Get all PENDING certificates from MongoDB
        List<CertificateData> pendingCerts = repository.findByStatus("PENDING");

        if (pendingCerts.isEmpty()) {
            return "No pending certificates to process.";
        }

        // 2. Prepare the data for the Tree
        List<String> leafHashes = new ArrayList<>();

        for (CertificateData cert : pendingCerts) {
            // We combine the unique data of the student to create a unique hash
            String originalString = cert.getStudentName() + cert.getCourseName() + cert.getGrade();
            String hash = HashUtil.sha256(originalString);
            leafHashes.add(hash);
        }

        // 3. Build the Merkle Tree
        MerkleTree tree = new MerkleTree(leafHashes);
        String rootHash = tree.getRoot();



        // 4. Update the Database (Mark them as PROCESSED)
        for (CertificateData cert : pendingCerts) {
            cert.setStatus("PROCESSED");
            repository.save(cert);
        }

        // --- NEW: SEND TO BLOCKCHAIN ---
        try {
            String txHash = blockchainService.writeRootHashToBlockchain(rootHash, "Batch-" + java.time.LocalDateTime.now());
            System.out.println("Blockchain Success! Tx: " + txHash);
            return "Batch Processed! Merkle Root: " + rootHash + " | Tx Hash: " + txHash;
        } catch (Exception e) {
            e.printStackTrace();
            return "Error writing to blockchain: " + e.getMessage();
        }

//        System.out.println("Generated Merkle Root: " + rootHash);
//
//        // This 'rootHash' is what we will send to the Blockchain in Week 2
//        return rootHash;
    }
}