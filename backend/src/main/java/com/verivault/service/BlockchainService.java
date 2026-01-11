package com.verivault.service;

import org.springframework.stereotype.Service;
import org.web3j.abi.FunctionEncoder;
import org.web3j.abi.datatypes.Function;
import org.web3j.abi.datatypes.Type;
import org.web3j.abi.datatypes.Utf8String;
import org.web3j.abi.datatypes.generated.Bytes32;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.protocol.http.HttpService;
import org.web3j.tx.RawTransactionManager;
import org.web3j.tx.TransactionManager;
import org.web3j.tx.gas.StaticGasProvider;

import java.math.BigInteger;
import java.util.Arrays;
import java.util.Collections;

@Service
public class BlockchainService {

    // 1. Polygon Amoy RPC URL (Public Node)
    private final String RPC_URL = "http://127.0.0.1:7545";

    // 2. YOUR WALLET PRIVATE KEY (Export from MetaMask)
    // IMPORTANT: Don't commit this to GitHub! Use Environment Variables in real life.
    private final String PRIVATE_KEY = "2c2d8ffccf12e3c38784c3a886beea7edef3199ce4f506a1c0003a2b5f29be60";

    // 3. YOUR CONTRACT ADDRESS (From Remix)
    private final String CONTRACT_ADDRESS = "0x05091E03C03d16726bc44608f0f55d68F798d3Dc";

    private final Web3j web3j;
    private final Credentials credentials;

    public BlockchainService() {
        // Connect to the Polygon Network
        this.web3j = Web3j.build(new HttpService(RPC_URL));
        // Load the wallet
        this.credentials = Credentials.create(PRIVATE_KEY);
    }

//    public String writeRootHashToBlockchain(String rootHash, String batchMetadata) throws Exception {
//        System.out.println("Connecting to Blockchain...");
//
//        // Prepare the function call: addBatch(bytes32 _rootHash, string _metadata)
//
//        // Convert String Hash to Bytes32 format required by Solidity
//        byte[] hashBytes = hexStringToByteArray(rootHash);
//
//        Function function = new Function(
//                "addBatch",  // Function name in Solidity
//                Arrays.<Type>asList(new Bytes32(hashBytes), new Utf8String(batchMetadata)),
//                Collections.emptyList() // Output parameters (none)
//        );
//
//        String encodedFunction = FunctionEncoder.encode(function);
//
//        // Transaction Manager handles Nonce and Signing automatically
//        TransactionManager txManager = new RawTransactionManager(web3j, credentials, 5777);
//
//        // Send the transaction
//        // Gas Limit: 300,000 | Gas Price: Automatic or defined
//        // Note: For production, we fetch current gas price. Here we use a static simplified provider or let manager handle it.
//        // Let's use a simple send transaction method via the manager:
//
//        String txHash = txManager.sendTransaction(
//                BigInteger.valueOf(30000000000L), // Gas Price (30 Gwei) - adjust if network is busy
//                BigInteger.valueOf(500000),       // Gas Limit
//                CONTRACT_ADDRESS,
//                encodedFunction,
//                BigInteger.ZERO
//        ).getTransactionHash();
//
//        System.out.println("Transaction Sent! Hash: " + txHash);
//        return txHash;
//    }

    public String writeRootHashToBlockchain(String rootHash, String batchMetadata) throws Exception {
        System.out.println("Connecting to Blockchain (Ganache)...");

        // 1. Prepare Function
        byte[] hashBytes = hexStringToByteArray(rootHash);
        Function function = new Function(
                "addBatch",
                Arrays.<Type>asList(new Bytes32(hashBytes), new Utf8String(batchMetadata)),
                Collections.emptyList()
        );
        String encodedFunction = FunctionEncoder.encode(function);

        // 2. Transaction Manager (Chain ID 1337 for Ganache)
        TransactionManager txManager = new RawTransactionManager(web3j, credentials, 1337);

        // 3. Send Transaction and CAPTURE THE RESPONSE OBJECT
        org.web3j.protocol.core.methods.response.EthSendTransaction response =
                txManager.sendTransaction(
                        BigInteger.valueOf(20_000_000_000L), // Gas Price (20 Gwei)
                        BigInteger.valueOf(500_000),         // Gas Limit
                        CONTRACT_ADDRESS,
                        encodedFunction,
                        BigInteger.ZERO
                );

        // 4. CRITICAL: CHECK FOR ERRORS
        if (response.hasError()) {
            // If the blockchain rejected it, this will tell us WHY.
            String errorMsg = response.getError().getMessage();
            System.err.println("!!! BLOCKCHAIN ERROR !!! : " + errorMsg);
            throw new RuntimeException("Blockchain rejected transaction: " + errorMsg);
        }

        String txHash = response.getTransactionHash();
        System.out.println("Transaction Sent! Hash: " + txHash);
        return txHash;
    }

    // Helper to convert Hex String to Byte Array
    private byte[] hexStringToByteArray(String s) {
        int len = s.length();
        byte[] data = new byte[len / 2];
        for (int i = 0; i < len; i += 2) {
            data[i / 2] = (byte) ((Character.digit(s.charAt(i), 16) << 4)
                    + Character.digit(s.charAt(i+1), 16));
        }
        return data;
    }
}