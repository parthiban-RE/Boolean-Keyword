package com.booleankey.model;

import java.util.Set;

public class UploadResponse {

    private String fileName;
    private Set<String> keywords;
    private String encryptedContent;
    private String encryptedKeywords;
    private String secretKey;

    public UploadResponse(String fileName, Set<String> keywords, String encryptedContent, String encryptedKeywords, String secretKey) {
        this.fileName = fileName;
        this.keywords = keywords;
        this.encryptedContent = encryptedContent;
        this.encryptedKeywords = encryptedKeywords;
        this.secretKey = secretKey;
    }

    public String getFileName() {
        return fileName;
    }

    public Set<String> getKeywords() {
        return keywords;
    }

    public String getEncryptedContent() {
        return encryptedContent;
    }

    public String getEncryptedKeywords() {
        return encryptedKeywords;
    }

    public String getSecretKey() {
        return secretKey;
    }
}
