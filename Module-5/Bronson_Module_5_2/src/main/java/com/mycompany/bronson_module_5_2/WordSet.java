/*
 * Wendy Bronson
 * CSD420 Advanced Java Programming
 * Module 11.3 Review - Redo of Module 5.2 Programming Assignment
 * December 20, 2026
 * Reads words from a text file and displays unique words
 * in ascending and descending order.
 */

package com.mycompany.bronson_module_5_2;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.Scanner;
import java.util.TreeSet;

/**
 * Reads words from a text file and displays the unique words
 * in ascending and descending alphabetical order.
 */
public class WordSet {

    /**
     * Reads the word collection and displays it in both sort orders.
     *
     * @param args command-line arguments; not used by this program
     */
    public static void main(String[] args) {
        // The input file is expected to be in the project's working directory.
        Path file = Path.of("collection_of_words.txt");

        try {
            // readWords returns a sorted set of the words from the file.
            NavigableSet<String> words = readWords(file);

            // Display the words in the set's natural, ascending order.
            System.out.println("Words in ascending order:");
            displayWords(words);

            // Display the same words in reverse alphabetical order.
            System.out.println("\nWords in descending order:");
            displayWords(words.descendingSet());
        } catch (IOException e) {
            // Report a problem if the input file cannot be read.
            System.out.println("Could not read collection_of_words.txt");
            e.printStackTrace();
        }
    }

    /**
     * Reads words from a file, converts them to lowercase, and stores
     * them in ascending order without duplicates.
     *
     * @param file the path to the text file
     * @return a sorted set containing the unique words from the file
     * @throws IOException if the file cannot be opened or read
     */
    static NavigableSet<String> readWords(Path file) throws IOException {
        // TreeSet keeps the words sorted and stores only one copy of each.
        NavigableSet<String> words = new TreeSet<>();

        // The scanner and reader are closed automatically after this block.
        try (Scanner input =
                 new Scanner(Files.newBufferedReader(file, StandardCharsets.UTF_8))) {

            // Separate words wherever the file contains nonletters or nondigits.
            input.useDelimiter("[^\\p{L}\\p{N}]+");

            while (input.hasNext()) {
                // Locale.ROOT makes lowercase conversion consistent across systems.
                String word = input.next().toLowerCase(Locale.ROOT);

                if (!word.isBlank()) {
                    words.add(word);
                }
            }
        }

        return words;
    }

    /**
     * Prints each word in the supplied collection on its own line.
     *
     * @param words the words to display
     */
    static void displayWords(Iterable<String> words) {
        for (String word : words) {
            System.out.println(word);
        }
    }
}