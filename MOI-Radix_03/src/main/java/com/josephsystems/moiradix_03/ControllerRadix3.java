package com.josephsystems.moiradix_03;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class ControllerRadix3 {

    @FXML private TextField txtNumeros;
    @FXML private HBox filaPrincipal;
    @FXML private GridPane gridColas;
    @FXML private Text txtInfo;

    private int[] arr;
    private int max;
    private int exp;

    public void btnSimular() {
        String[] partes = txtNumeros.getText().split(",");
        arr = new int[partes.length];

        for (int i = 0; i < partes.length; i++)
            arr[i] = Integer.parseInt(partes[i].trim());

        max = getMax(arr);
        exp = 1;

        crearColasVisuales();
        mostrarFilaPrincipal();

        txtInfo.setText("Procesando dígito de unidades...");

        ejecutarPaso();
    }

    private void ejecutarPaso() {
        if (max / exp == 0) {
            txtInfo.setText("Orden completo ✔");
            mostrarFilaPrincipal();
            return;
        }

        colocarEnColas(exp);

        PauseTransition pausa = new PauseTransition(Duration.seconds(2));
        pausa.setOnFinished(e -> {
            recuperarDeColas();
            mostrarFilaPrincipal();
            exp *= 10;
            txtInfo.setText("Procesando siguiente dígito...");
            ejecutarPaso();
        });
        pausa.play();
    }

    private void crearColasVisuales() {
        gridColas.getChildren().clear();

        for (int i = 0; i < 10; i++) {
            VBox cola = new VBox(5);
            cola.setStyle("-fx-padding:10; -fx-border-color:white; -fx-border-width:2; "
                    + "-fx-background-color:#4ecdc4; -fx-border-radius:10;");
            cola.setMinSize(80, 120);

            Text label = new Text("Cola " + i);
            label.setStyle("-fx-fill:black; -fx-font-weight:bold;");

            cola.getChildren().add(label);

            gridColas.add(cola, i % 5, i / 5);
        }
    }

    private void colocarEnColas(int exp) {
        limpiarColas();

        for (int n : arr) {
            int dig = (n / exp) % 10;
            VBox cola = (VBox) gridColas.getChildren().get(dig);

            Text t = new Text(String.valueOf(n));
            t.setStyle("-fx-fill:black; -fx-font-size:16; -fx-font-weight:bold;");

            cola.getChildren().add(t);
        }
    }

    private void limpiarColas() {
        for (int i = 0; i < 10; i++) {
            VBox cola = (VBox) gridColas.getChildren().get(i);
            cola.getChildren().removeIf(n -> n instanceof Text && !((Text)n).getText().contains("Cola"));
        }
    }

    private void recuperarDeColas() {
        int idx = 0;

        for (int i = 0; i < 10; i++) {
            VBox cola = (VBox) gridColas.getChildren().get(i);

            for (int j = 1; j < cola.getChildren().size(); j++) {
                Text t = (Text) cola.getChildren().get(j);
                arr[idx++] = Integer.parseInt(t.getText());
            }
        }
    }

    private void mostrarFilaPrincipal() {
        filaPrincipal.getChildren().clear();

        for (int n : arr) {
            Text t = new Text(String.valueOf(n));
            t.setStyle("-fx-fill:white; -fx-font-size:22; -fx-background-color:#457b9d; "
                    + "-fx-padding:10; -fx-background-radius:10;");
            filaPrincipal.getChildren().add(t);
        }
    }

    private int getMax(int[] arr) {
        int max = arr[0];
        for (int n : arr)
            if (n > max) max = n;
        return max;
    }
}