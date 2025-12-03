package com.josephsystems.moiradix_01;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public class ControllerRadix1 {

    @FXML
    private TextField txtNumeros;

    @FXML
    private HBox contenedorBarras;

    public void btnOrdenar() {
        contenedorBarras.getChildren().clear();

        String[] partes = txtNumeros.getText().split(",");
        int[] arr = new int[partes.length];

        for (int i = 0; i < partes.length; i++) {
            arr[i] = Integer.parseInt(partes[i].trim());
        }

        mostrarBarras(arr);

        radixSort(arr);

        mostrarBarras(arr);
    }

    private void mostrarBarras(int[] arr) {
        contenedorBarras.getChildren().clear();

        for (int num : arr) {
            VBox vbox = new VBox(5);
            vbox.setStyle("-fx-alignment: BOTTOM_CENTER;");

            Rectangle rect = new Rectangle(40, num * 3);
            rect.setStyle("-fx-fill:#a8dadc; -fx-stroke:white; -fx-stroke-width:2;");

            Text label = new Text(String.valueOf(num));
            label.setStyle("-fx-fill:white; -fx-font-size:14; -fx-font-weight:bold;");

            vbox.getChildren().addAll(rect, label);
            contenedorBarras.getChildren().add(vbox);
        }
    }

    private void radixSort(int[] arr) {
        int max = getMax(arr);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    private void countingSort(int[] arr, int exp) {
        int[] output = new int[arr.length];
        int[] count = new int[10];

        for (int n : arr)
            count[(n / exp) % 10]++;

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = arr.length - 1; i >= 0; i--) {
            int index = (arr[i] / exp) % 10;
            output[count[index] - 1] = arr[i];
            count[index]--;
        }

        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    private int getMax(int[] arr) {
        int max = arr[0];
        for (int n : arr)
            if (n > max) max = n;
        return max;
    }
}