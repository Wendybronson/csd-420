/*
 * Wendy Bronson
 * CSD420 Advanced Java Programming
 * Module 11.3 Review - Redo of Module 5.2 Programming Assignment
 * December 20, 2026
 * Tests the word-reading, duplicate-removal, and ordering behavior.
 */

package com.mycompany.bronson_module_5_2;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.NavigableSet;

/**
 * Checks that WordSet removes duplicate words and returns
 * the words in ascending and descending order.
 */
public class WordSetTest {

    /**
     * Creates a temporary input file and checks the results from WordSet.
     *
     * @param args command-line arguments; not used by this test
     * @throws Exception if the temporary file cannot be created, written, or read
     */
    public static void main(String[] args) throws Exception {
        // Use a temporary file so the test does not change the regular input file.
        Path testFile = Files.createTempFile("word-test", ".txt");

        try {
            // Repeated words with different capitalization check duplicate removal.
            Files.writeString(
                testFile,
                "Pear apple APPLE banana pear.",
                StandardCharsets.UTF_8
            );

            // Read the test words using the method being checked.
            NavigableSet<String> words = WordSet.readWords(testFile);

            // Copy each order into a list so it can be compared with expected results.
            List<String> ascending = new ArrayList<>(words);
            List<String> descending =
                new ArrayList<>(words.descendingSet());

            // Confirm that words are lowercase, unique, and in ascending order.
            if (!ascending.equals(List.of("apple", "banana", "pear"))) {
                throw new AssertionError("Ascending order or duplicate removal failed.");
            }

            // Confirm that the same words appear in descending order.
            if (!descending.equals(List.of("pear", "banana", "apple"))) {
                throw new AssertionError("Descending order failed.");
            }

            System.out.println("All tests passed.");
        } finally {
            // Delete the temporary file even if a test check fails.
            Files.deleteIfExists(testFile);
        }
    }
}