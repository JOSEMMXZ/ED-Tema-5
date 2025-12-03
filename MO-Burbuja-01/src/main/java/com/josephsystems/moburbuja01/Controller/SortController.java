package com.josephsystems.moburbuja01.Controller;

import javafx.animation.FillTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import java.util.*;

public class SortController {

    @FXML
    private AnchorPane paneBars;
    @FXML
    private Button btnSort, btnGenerate;
    @FXML
    private ChoiceBox<String> speedChoice;
    @FXML
    private Label lblComparisons, lblSwaps;

    private List<Rectangle> bars = new ArrayList<>();
    private int[] values;
    private int comparisons = 0, swaps = 0;
    private double animationSpeed = 300; // milisegundos

    public void initialize() {
        // Opciones de velocidad
        speedChoice.getItems().addAll("Lento", "Medio", "Rápido");
        speedChoice.setValue("Medio");
        speedChoice.setOnAction(e -> ajustarVelocidad());

        generarBarras();

        btnGenerate.setOnAction(e -> generarBarras());
        btnSort.setOnAction(e -> ordenarBurbuja());
    }

    private void ajustarVelocidad() {
        switch (speedChoice.getValue()) {
            case "Lento":
                animationSpeed = 600;
                break;
            case "Medio":
                animationSpeed = 300;
                break;
            case "Rápido":
                animationSpeed = 100;
                break;
        }
    }

    private void generarBarras() {
        paneBars.getChildren().clear();
        bars.clear();
        comparisons = 0;
        swaps = 0;
        lblComparisons.setText("Comparaciones: 0");
        lblSwaps.setText("Intercambios: 0");

        Random random = new Random();
        int n = 10;
        values = new int[n];
        double width = paneBars.getPrefWidth() / n;

        for (int i = 0; i < n; i++) {
            values[i] = random.nextInt(200) + 50;
            Rectangle bar = new Rectangle(width - 8, values[i]);
            bar.setFill(Color.CORNFLOWERBLUE);
            bar.setLayoutX(i * width + 4);
            bar.setLayoutY(paneBars.getPrefHeight() - values[i]);
            bars.add(bar);
            paneBars.getChildren().add(bar);
        }
    }

    private void ordenarBurbuja() {
        btnSort.setDisable(true);
        btnGenerate.setDisable(true);
        SequentialTransition st = new SequentialTransition();

        for (int i = 0; i < values.length - 1; i++) {
            for (int j = 0; j < values.length - i - 1; j++) {
                comparisons++;
                int a = values[j];
                int b = values[j + 1];

                lblComparisons.setText("Comparaciones: " + comparisons);

                Rectangle barA = bars.get(j);
                Rectangle barB = bars.get(j + 1);

                FillTransition highlightA = new FillTransition(Duration.millis(animationSpeed / 2), barA, Color.CORNFLOWERBLUE, Color.GOLD);
                FillTransition highlightB = new FillTransition(Duration.millis(animationSpeed / 2), barB, Color.CORNFLOWERBLUE, Color.GOLD);
                FillTransition resetA = new FillTransition(Duration.millis(animationSpeed / 2), barA, Color.GOLD, Color.CORNFLOWERBLUE);
                FillTransition resetB = new FillTransition(Duration.millis(animationSpeed / 2), barB, Color.GOLD, Color.CORNFLOWERBLUE);

                st.getChildren().addAll(highlightA, highlightB);

                if (a > b) {
                    swaps++;
                    lblSwaps.setText("Intercambios: " + swaps);

                    // Intercambiar valores
                    values[j] = b;
                    values[j + 1] = a;

                    double dx = barB.getLayoutX() - barA.getLayoutX();

                    TranslateTransition moveA = new TranslateTransition(Duration.millis(animationSpeed), barA);
                    TranslateTransition moveB = new TranslateTransition(Duration.millis(animationSpeed), barB);
                    moveA.setByX(dx);
                    moveB.setByX(-dx);

                    int finalJ = j;
                    moveA.setOnFinished(ev -> {
                        double xA = barA.getLayoutX();
                        barA.setLayoutX(barB.getLayoutX());
                        barB.setLayoutX(xA);
                        bars.set(finalJ, barB);
                        bars.set(finalJ + 1, barA);
                    });

                    st.getChildren().addAll(moveA, moveB);
                }

                st.getChildren().addAll(resetA, resetB);
            }
        }

        st.setOnFinished(e -> {
            btnSort.setDisable(false);
            btnGenerate.setDisable(false);
        });
        st.play();
    }
}