package com.josephsystems.moemezclad_01;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class HelloController {

    @FXML private TextField txtNumeros;
    @FXML private HBox panelBarras;

    @FXML
    public void ordenar() {
        try {
            String[] partes = txtNumeros.getText().split(",");
            int[] datos = new int[partes.length];

            for (int i = 0; i < partes.length; i++)
                datos[i] = Integer.parseInt(partes[i].trim());

            mergeSort(datos, 0, datos.length - 1);
            mostrarBarras(datos);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void mergeSort(int[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int mid = (inicio + fin) / 2;
            mergeSort(arr, inicio, mid);
            mergeSort(arr, mid + 1, fin);
            mezclar(arr, inicio, mid, fin);
        }
    }

    private void mezclar(int[] arr, int inicio, int mid, int fin) {
        int[] temp = new int[fin - inicio + 1];
        int i = inicio, j = mid + 1, k = 0;

        while (i <= mid && j <= fin) {
            if (arr[i] < arr[j]) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= fin) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, inicio, temp.length);
    }

    private void mostrarBarras(int[] datos) {
        panelBarras.getChildren().clear();
        for (int val : datos) {
            Rectangle r = new Rectangle(30, val * 4);
            r.setFill(Color.rgb(40 + val * 5, 100, 200));
            panelBarras.getChildren().add(r);
        }
    }
}