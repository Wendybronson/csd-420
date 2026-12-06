/**
 * Wendy Bronson
 * CSD 420 Advanced Java Programming
 * Module 8.2 Programming Assignment
 * November 29, 2026
 * Displays random letters, digits, and symbols in a text area.
 *
 * <p>Three separate threads generate 10,000 characters each. Each character
 * is added to the text area as it is generated.</p>
 *
 * <p>Attribution: Uses multithreading and Swing concepts from the Module 8
 * reading and examples. </p>
 */
package com.mycompany.bronson_module_8_2;

import java.awt.BorderLayout;
import java.awt.Font;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class BronsonThreeThreads extends JFrame {
    
 private final JTextArea outputArea = new JTextArea(20, 60);
    private final JLabel statusLabel =
            new JLabel("Generating characters...");
    private final AtomicInteger completedThreads = new AtomicInteger(0);
    
     /**
     * Creates the application window and prepares the text area.
     */

    public BronsonThreeThreads() {
        setTitle("Three Threads Character Display");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        outputArea.setEditable(false);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));

        add(new JScrollPane(outputArea), BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        setSize(800, 500);
        setLocationRelativeTo(null);
    }

    /**
     * Starts one thread that randomly selects and displays characters
     * from the supplied character set.
     *
     * @param threadName name for the new thread
     * @param characters characters this thread may display
     */
    private void startCharacterThread(String threadName, String characters) {
        Thread worker = new Thread(() -> {
            for (int count = 0; count < 10_000; count++) {
                int index = ThreadLocalRandom.current()
                        .nextInt(characters.length());
                char nextCharacter = characters.charAt(index);

                // Swing components are updated on the Event Dispatch Thread.
                SwingUtilities.invokeLater(
                        () -> outputArea.append(
                                Character.toString(nextCharacter))
                );
            }

            if (completedThreads.incrementAndGet() == 3) {
                SwingUtilities.invokeLater(
                        () -> statusLabel.setText(
                                "Finished: 10,000 letters, 10,000 digits, "
                                + "and 10,000 symbols."
                        )
                );
            }
        }, threadName);

        worker.start();
    }

    private void startThreads() {
        startCharacterThread(
                "Letter Thread", "abcdefghijklmnopqrstuvwxyz");
        startCharacterThread(
                "Digit Thread", "0123456789");
        startCharacterThread(
                "Symbol Thread", "!@#$%&*");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            BronsonThreeThreads application = new BronsonThreeThreads();
            application.setVisible(true);
            application.startThreads();
        });
    }
}