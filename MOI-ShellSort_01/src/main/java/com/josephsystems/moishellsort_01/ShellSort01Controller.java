package com.josephsystems.moishellsort_01;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.layout.VBox;

public class ShellSort01Controller {

    @FXML private TextField txtNumeros;
    @FXML private HBox contenedorBarras;

    private int[] datos;

    @FXML
    public void ordenarShell() {
        try {
            String[] partes = txtNumeros.getText().split(",");
            datos = new int[partes.length];

            for (int i = 0; i < partes.length; i++)
                datos[i] = Integer.parseInt(partes[i].trim());

            mostrarBarras();

            new Thread(() -> shellSortAnimado()).start();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void mostrarBarras() {
        Platform.runLater(() -> {
            contenedorBarras.getChildren().clear();

            for (int n : datos) {

                // Texto arriba de la barra
                Text numero = new Text(String.valueOf(n));
                numero.setFill(Color.WHITE);
                numero.setStyle("-fx-font-size: 16; -fx-font-weight: bold;");

                // Barra del número
                Rectangle barra = new Rectangle(35, n * 8, Color.CORNFLOWERBLUE);
                barra.setArcHeight(10);
                barra.setArcWidth(10);

                // Contenedor vertical para número + barra
                VBox box = new VBox(5, numero, barra);
                box.setAlignment(javafx.geometry.Pos.BOTTOM_CENTER);

                contenedorBarras.getChildren().add(box);
            }
        });
    }

    private void shellSortAnimado() {
        int n = datos.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {
                int temp = datos[i];
                int j;

                for (j = i; j >= gap && datos[j - gap] > temp; j -= gap) {
                    datos[j] = datos[j - gap];
                    actualizarVista();
                    dormir();
                }

                datos[j] = temp;
                actualizarVista();
            }
        }
    }

    private void actualizarVista() {
        Platform.runLater(this::mostrarBarras);
    }

    private void dormir() {
        try { Thread.sleep(350); } catch (InterruptedException e) {}
    }
}