package com.josephsystems.moemezclad_02;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML private TextField txtEntrada;
    @FXML private TextArea txtA, txtB, txtFinal;

    @FXML
    public void procesar() {
        String[] partes = txtEntrada.getText().split(",");
        int[] arr = new int[partes.length];

        for (int i = 0; i < partes.length; i++)
            arr[i] = Integer.parseInt(partes[i].trim());

        // División simulada
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();

        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) a.append(arr[i]).append(" ");
            else b.append(arr[i]).append(" ");
        }

        txtA.setText(a.toString());
        txtB.setText(b.toString());

        mergeSort(arr, 0, arr.length - 1);

        StringBuilder fin = new StringBuilder();
        for (int n : arr) fin.append(n).append(" ");

        txtFinal.setText(fin.toString());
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
}
