# 🔒 VeriVault - Decentralized Document Verification System

> A Hybrid Blockchain Application ensuring tamper-proof digital certificates using Merkle Trees and Ethereum Smart Contracts.

![Java](https://img.shields.io/badge/Backend-Java%20Spring%20Boot-orange)
![Blockchain](https://img.shields.io/badge/Blockchain-Ethereum%20%2F%20Solidity-blue)
![Frontend](https://img.shields.io/badge/Frontend-React.js%20%2B%20Vite-blueviolet)
![Database](https://img.shields.io/badge/Database-MongoDB-green)

## 📖 Overview
VeriVault solves the problem of **Fake Degree Certificates** and **High Blockchain Storage Costs**. 

Instead of storing entire student records on the Blockchain (which is expensive and slow), VeriVault uses a **Merkle Tree Data Structure** to cryptographically compress thousands of records into a single **Root Hash**. This Root Hash is anchored on the Ethereum Blockchain, ensuring 100% data immutability with **99% lower gas fees**.

## 🏗 Architecture
**Hybrid Web3 Architecture:**
1.  **Client:** React.js Dashboard for Admins & Public Verification Portal.
2.  **Server:** Spring Boot Backend handles data aggregation and hashing.
3.  **Engine:** Custom Merkle Tree implementation (Java).
4.  **Ledger:** Ethereum Smart Contract (Solidity) stores only the Root Hash.

## ✨ Key Features
* **Batch Processing:** Aggregates multiple certificates into one transaction.
* **Cost Optimization:** Uses Merkle Proofs to verify data without revealing the entire dataset.
* **Immutable Ledger:** Once anchored, the Root Hash cannot be altered.
* **Public Verification:** Anyone with a Certificate ID can verify authenticity instantly.

## 🛠 Tech Stack
* **Backend:** Java 17, Spring Boot, Web3j (Blockchain Connector).
* **Frontend:** React.js, Axios, CSS Modules.
* **Smart Contract:** Solidity (Remix IDE / Ganache).
* **Database:** MongoDB (NoSQL).
* **Tools:** Postman, Ganache (Local Blockchain), Maven.

## 🚀 How to Run

### 1. Prerequisites
* Java JDK 17+
* Node.js & npm
* MongoDB (Local or Atlas)
* Ganache (for local blockchain)

### 2. Setup Blockchain
* Open Ganache and grab a Private Key.
* Deploy `VeriVault.sol` (in `/contracts` folder) using Remix.
* Copy the **Contract Address**.

### 3. Setup Backend
* Navigate to `/backend`.
* Update `BlockchainService.java` with your Ganache Private Key & Contract Address.
* Run `VeriVaultApplication.java`.

### 4. Setup Frontend
* Navigate to `/frontend`.
* Run `npm install`.
* Run `npm run dev`.

## 📸 Screenshots
<img width="1909" height="1075" alt="Screenshot 2026-01-06 215503" src="https://github.com/user-attachments/assets/261d33c1-07b0-4875-8139-3b7b776baa61" />
<img width="2879" height="1637" alt="Screenshot 2026-01-06 215725" src="https://github.com/user-attachments/assets/86230795-f916-4ece-b18d-a740eed3d0a5" />
<img width="2878" height="1626" alt="Screenshot 2026-01-06 215646" src="https://github.com/user-attachments/assets/87623eb6-3e27-48b8-9448-c416bb726849" />
<img width="2859" height="1782" alt="Screenshot 2026-01-06 215632" src="https://github.com/user-attachments/assets/d1271ca5-6552-4414-a214-c9d1c6c5694c" />
