package com.verivault.core;

import java.util.ArrayList;
import java.util.List;

public class MerkleTree {
    private List<String> transactions;
    private String root;

    public MerkleTree(List<String> transactions) {
        this.transactions = transactions;
        this.root = buildTree(transactions);
    }

    public String getRoot() {
        return root;
    }

    // Recursive function to build the tree from bottom up
    private String buildTree(List<String> txList) {
        // Base Case 1: Empty list
        if (txList.isEmpty()) return "";

        // Base Case 2: We reached the Root (only 1 item left)
        if (txList.size() == 1) return txList.get(0);

        List<String> newLevel = new ArrayList<>();

        // Loop through the list in pairs
        for (int i = 0; i < txList.size(); i += 2) {
            String left = txList.get(i);
            // If odd number of items, duplicate the last one
            String right = (i + 1 < txList.size()) ? txList.get(i + 1) : left;

            // Combine and Hash
            String combinedHash = HashUtil.sha256(left + right);
            newLevel.add(combinedHash);
        }

        // Recursive call (move up one level)
        return buildTree(newLevel);
    }
}