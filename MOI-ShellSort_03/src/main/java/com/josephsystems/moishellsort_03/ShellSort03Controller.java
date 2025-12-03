package com.josephsystems.moishellsort_03;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.scene.layout.VBox;

public class ShellSort03Controller {

    @FXML private TextField txtNumeros;
    @FXML private HBox contenedor;

    private int[] datos;

    @FXML
    public void ordenarShell() {
        String[] partes = txtNumeros.getText().split(",");
        datos = new int[partes.length];

        for (int i = 0; i < partes.length; i++)
            datos[i] = Integer.parseInt(partes[i].trim());

        mostrar();

        new Thread(this::shellAnimado).start();
    }

    private void mostrar() {
        Platform.runLater(() -> {
            contenedor.getChildren().clear();
            for (int n : datos) {

                Text txt = new Text(String.valueOf(n));
                txt.setFill(Color.WHITE);
                txt.setStyle("-fx-font-size:16;");

                Rectangle barra = new Rectangle(40, n * 5, Color.DEEPSKYBLUE);
                barra.setArcHeight(10);
                barra.setArcWidth(10);

                VBox v = new VBox(5, txt, barra);
                v.setAlignment(javafx.geometry.Pos.BOTTOM_CENTER);

                contenedor.getChildren().add(v);
            }
        });
    }

    private void shellAnimado() {
        int n = datos.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {
                int temp = datos[i];
                int j;

                for (j = i; j >= gap && datos[j - gap] > temp; j -= gap) {
                    datos[j] = datos[j - gap];
                    mostrar();
                    dormir();
                }

                datos[j] = temp;
                mostrar();
            }
        }
    }

    private void dormir() {
        try { Thread.sleep(300); } catch (Exception e) {}
    }
}