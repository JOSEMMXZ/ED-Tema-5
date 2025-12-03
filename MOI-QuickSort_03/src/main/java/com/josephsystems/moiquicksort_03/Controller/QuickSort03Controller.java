package com.josephsystems.moiquicksort_03.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;

public class QuickSort03Controller {

    @FXML
    private TextField txtNumeros;

    @FXML
    private HBox contenedor;

    private int[] arr;

    @FXML
    private void ordenar() {
        try {
            String[] parts = txtNumeros.getText().split(",");
            arr = new int[parts.length];

            for (int i = 0; i < parts.length; i++)
                arr[i] = Integer.parseInt(parts[i].trim());

            dibujar();
            quickSort(arr, 0, arr.length - 1);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void dibujar() {
        contenedor.getChildren().clear();

        for (int n : arr) {
            VBox v = new VBox();
            v.setSpacing(5);
            v.setAlignment(javafx.geometry.Pos.BOTTOM_CENTER);

            Label numero = new Label(String.valueOf(n));
            numero.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #0a3d62;");

            Rectangle r = new Rectangle(25, n * 5);
            r.setFill(Color.CORNFLOWERBLUE);
            r.setArcHeight(10);
            r.setArcWidth(10);

            v.getChildren().addAll(numero, r);
            contenedor.getChildren().add(v);
        }
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int p = partition(arr, low, high);
            dibujar();
            try { Thread.sleep(350); } catch (Exception ignored) {}

            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] < pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                dibujar();
                try { Thread.sleep(300); } catch (Exception ignored) {}
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
