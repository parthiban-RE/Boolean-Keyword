package com.booleankey.service;

import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.stereotype.Service;

import java.io.*;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchableEncryption {

    private static final String ALGORITHM = "AES";

    // Method to encrypt a file
    public byte[] encryptFileContent(byte[] fileContent, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        return cipher.doFinal(fileContent);
    }
      
    public byte[] decryptFileContent(byte[] Content, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.DECRYPT_MODE, secretKey);
        return cipher.doFinal(Content);
    }
    
    // Generate a secret key for AES encryption
    public SecretKey generateKey() throws NoSuchAlgorithmException {
        KeyGenerator keyGen = KeyGenerator.getInstance(ALGORITHM);
        keyGen.init(256); // for AES-256
        return keyGen.generateKey();
    }

    // Encrypt keywords for searchable index
    public String generateSearchableIndex(List<String> keywords, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);

        StringBuilder searchableIndexBuilder = new StringBuilder();
        for (String keyword : keywords) {
            byte[] encrypted = cipher.doFinal(keyword.getBytes());
            String encryptedKeyword = Base64.getEncoder().encodeToString(encrypted);
            searchableIndexBuilder.append(encryptedKeyword).append(",");
        }

        // Remove the last comma
        if (searchableIndexBuilder.length() > 0) {
            searchableIndexBuilder.deleteCharAt(searchableIndexBuilder.length() - 1);
        }

        return searchableIndexBuilder.toString();
    }

    // Encrypt the query keyword for searching
    public String encryptKeyword(String keyword, SecretKey secretKey) throws Exception {
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey);
        byte[] encrypted = cipher.doFinal(keyword.getBytes());
        return Base64.getEncoder().encodeToString(encrypted);
    }

    // Search the searchable index for a query using Boolean logic
    public boolean searchQuery(List<String> searchableIndex, String query, SecretKey secretKey) throws Exception {
        String[] tokens = query.toLowerCase().split("\\s+");
        boolean result = false;
        String operator = "OR";

        for (String token : tokens) {
            if (token.equals("and") || token.equals("or") || token.equals("not")) {
                operator = token;
            } else {
                String encryptedToken = encryptKeyword(token, secretKey);
                boolean contains = searchableIndex.contains(encryptedToken);
                switch (operator) {
                    case "and":
                        result = result && contains;
                        break;
                    case "or":
                        result = result || contains;
                        break;
                    case "not":
                        result = result && !contains;
                        break;
                    default:
                        result = contains;
                        break;
                }
            }
        }
        return result;
    }
    
    
}
