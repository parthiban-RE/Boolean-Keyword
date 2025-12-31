package com.booleankey.service;

import org.apache.tika.Tika;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.*;
@Service
public class KeywordExtractor {

	
	//@Value("${BASE_DIRECTORY_PATH}")
    //private static String baseDirectoryPath;
	    
	
	public List<String> extractKeywords(InputStream inputStream) {
        Tika tika = new Tika();
        try {
            // Extract text content from the input stream
            String fileContent = tika.parseToString(inputStream);

            // Split text into words and filter out common words (basic example)
            String[] words = fileContent.split("\\W+");
            Set<String> keywordSet = new HashSet<>();
            List<String> commonWords = Arrays.asList("the", "is", "in", "at", "of", "on", "and", "a", "with", "what", "there", "to",
                    "this", "was", "these", "above", "without", "using", "them", "then", "they", "very", "well", "write", "even", "will",
                    "more", "used", "get", "123", "456", "789", "about", "after", "all", "also", "an", "any", "are", "as", "be", "because",
                    "been", "but", "by", "can", "come", "could", "day", "do", "down", "each", "find", "first", "for", "from", "go", "good",
                    "great", "had", "has", "have", "he", "her", "him", "his", "how", "I", "if", "into", "it", "its", "just", "know", "like",
                    "look", "make", "man", "many", "me", "my", "new", "no", "not", "now", "number", "of", "one", "only", "or", "other",
                    "our", "out", "people", "say", "see", "she", "so", "some", "take", "tell", "than", "that", "the", "their", "them", "then",
                    "there", "these", "they", "thing", "think", "this", "those", "time", "to", "two", "up", "use", "very", "want", "way",
                    "we", "well", "what", "when", "which", "who", "will", "with", "would", "year", "you", "your");
            for (String word : words) {
                if (word.length() > 3 && !commonWords.contains(word.toLowerCase())) {
                    keywordSet.add(word.toLowerCase());
                }
            }

            // Convert set to list and return
            return new ArrayList<>(keywordSet);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void main(String[] args) {
        KeywordExtractor extractor = new KeywordExtractor();
        byte[] fileBytes = {/* Your byte array containing file content */};
        List<String> keywords = extractor.extractKeywords(new ByteArrayInputStream(fileBytes));
        System.out.println("Extracted Keywords: " + keywords);
    }
}
