/*
 * Wendy Bronson
 * File: Bronson_Module_7_2.java
 * Course: CSD 420 Advanced Java Programming
 * Assignment: Module 7.2
 * November 29, 2026
 *
 * Purpose:
 * Displays four JavaFX circles styled with an external CSS file.
 * All circles use the "circle" style class. The third and fourth
 * circles use IDs to apply red and green fill colors.
 *
 * The testCircles method checks that the program creates four circles
 * and applies the required style class, outlines, and fill colors.
 *
 * Stylesheet: mystyle.css
 *
 * @author Wendy Bronson
 */

package com.mycompany.bronson_module_7_2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class CircleCSSDemo extends Application {

    private Circle[] circles;

    @Override
    public void start(Stage stage) {
        circles = new Circle[] {
            createCircle(null),
            createCircle(null),
            createCircle("redCircle"),
            createCircle("greenCircle")
        };

        HBox layout = new HBox(10, circles);
        Scene scene = new Scene(layout, 220, 100);

        scene.getStylesheets().add(
            getClass().getResource("/mystyle.css").toExternalForm()
        );

        stage.setTitle("Circle CSS Demo");
        stage.setScene(scene);
        stage.show();

        // Apply the stylesheet before checking the circle colors.
        layout.applyCss();
        testCircles();
    }

    /**
     * Creates a circle and assigns the shared CSS class.
     *
     * @param id the CSS ID to assign, or null if the circle has no ID
     * @return the styled circle
     */
    private Circle createCircle(String id) {
        Circle circle = new Circle(22);
        circle.getStyleClass().add("circle");

        if (id != null) {
            circle.setId(id);
        }

        return circle;
    }

    /**
     * Checks the number of circles and confirms their CSS styling.
     */
    private void testCircles() {
        if (circles.length != 4) {
            throw new AssertionError("The program should display four circles.");
        }

        for (Circle circle : circles) {
            if (!circle.getStyleClass().contains("circle")) {
                throw new AssertionError(
                    "Each circle needs the circle style class."
                );
            }

            if (!Color.BLACK.equals(circle.getStroke())) {
                throw new AssertionError(
                    "Each circle should have a black outline."
                );
            }
        }

        if (!Color.WHITE.equals(circles[0].getFill())
                || !Color.WHITE.equals(circles[1].getFill())) {
            throw new AssertionError(
                "The first two circles should be white."
            );
        }

        if (!Color.RED.equals(circles[2].getFill())) {
            throw new AssertionError(
                "The third circle should be red."
            );
        }

        if (!Color.web("green").equals(circles[3].getFill())) {
            throw new AssertionError(
                "The fourth circle should be green."
            );
        }

        System.out.println("All circle tests passed.");
    }

    /**
     * Starts the JavaFX application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}