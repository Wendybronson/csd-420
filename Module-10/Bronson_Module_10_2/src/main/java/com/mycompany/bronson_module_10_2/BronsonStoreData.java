/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bronson_module_10_2;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.sql.*;

/**
 * Displays and updates a fan record in the MySQL database.
 *
 * @author Wendy Bronson
 */
public class BronsonStoreData extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final String DB_URL =
        "jdbc:mysql://localhost:3306/databasedb";
private static final String DB_USER = "student1";
private static final String DB_PASSWORD = "pass";

    private final JTextField idField = new JTextField(10);
    private final JTextField firstNameField = new JTextField(20);
    private final JTextField lastNameField = new JTextField(20);
    private final JTextField favoriteTeamField = new JTextField(20);

    /**
     * Builds and displays the window for finding and updating a fan record.
     */
    public void storeData() {
        setTitle("Fan Record");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel fieldsPanel = new JPanel(new GridLayout(4, 2, 8, 8));
        fieldsPanel.add(new JLabel("ID:"));
        fieldsPanel.add(idField);
        fieldsPanel.add(new JLabel("First name:"));
        fieldsPanel.add(firstNameField);
        fieldsPanel.add(new JLabel("Last name:"));
        fieldsPanel.add(lastNameField);
        fieldsPanel.add(new JLabel("Favorite team:"));
        fieldsPanel.add(favoriteTeamField);

        JButton displayButton = new JButton("Display");
        JButton updateButton = new JButton("Update");
        
    
 

        displayButton.addActionListener(e -> displayRecord());
        updateButton.addActionListener(e -> updateRecord());

        JPanel buttonsPanel = new JPanel(new FlowLayout());
        buttonsPanel.add(displayButton);
        buttonsPanel.add(updateButton);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        mainPanel.add(fieldsPanel, BorderLayout.CENTER);
        mainPanel.add(buttonsPanel, BorderLayout.SOUTH);

        setContentPane(mainPanel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
 /**
 * Opens a connection to the assignment database.
 *
 * @return a connection to databasedb
 * @throws ClassNotFoundException if the MySQL driver is unavailable
 * @throws SQLException if the database connection fails
 */
private Connection connectToDatabase()
        throws ClassNotFoundException, SQLException {
    Class.forName("com.mysql.cj.jdbc.Driver");
    return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
}
    

   /**
 * Finds a fan by ID and displays the database values in the text fields.
 */
private void displayRecord() {
    int id;

    try {
        id = Integer.parseInt(idField.getText().trim());
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(
                this, "Enter a whole number for the ID.");
        return;
    }

    String sql = "SELECT firstname, lastname, favoriteTeam "
            + "FROM fans WHERE ID = ?";

    try (Connection connection = connectToDatabase();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setInt(1, id);

        try (ResultSet results = statement.executeQuery()) {
            if (results.next()) {
                firstNameField.setText(results.getString("firstname"));
                lastNameField.setText(results.getString("lastname"));
                favoriteTeamField.setText(results.getString("favoriteTeam"));
            } else {
                firstNameField.setText("");
                lastNameField.setText("");
                favoriteTeamField.setText("");

                JOptionPane.showMessageDialog(
                        this, "No fan record was found for ID " + id + ".");
            }
        }
    } catch (ClassNotFoundException | SQLException ex) {
        JOptionPane.showMessageDialog(
                this,
                "Could not retrieve the record: " + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
    }
}

    /**
 * Saves the edited text-field values to the matching fan record.
 */
private void updateRecord() {
    int id;

    try {
        id = Integer.parseInt(idField.getText().trim());
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(
                this, "Enter a whole number for the ID.");
        return;
    }

    String sql = "UPDATE fans SET firstname = ?, lastname = ?, "
            + "favoriteTeam = ? WHERE ID = ?";

    try (Connection connection = connectToDatabase();
         PreparedStatement statement = connection.prepareStatement(sql)) {

        statement.setString(1, firstNameField.getText().trim());
        statement.setString(2, lastNameField.getText().trim());
        statement.setString(3, favoriteTeamField.getText().trim());
        statement.setInt(4, id);

        int rowsUpdated = statement.executeUpdate();

        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(this, "Record updated.");
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "No changes were saved. Check that the ID exists "
                    + "and that at least one value changed.");
        }
    } catch (ClassNotFoundException | SQLException ex) {
        JOptionPane.showMessageDialog(
                this,
                "Could not update the record: " + ex.getMessage(),
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
    }
}

    /**
     * Starts the application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BronsonStoreData().storeData());
    }
}