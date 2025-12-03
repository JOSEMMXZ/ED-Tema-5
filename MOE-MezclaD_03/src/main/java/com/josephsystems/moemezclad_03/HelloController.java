package com.josephsystems.moemezclad_03;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML private TextField txtEntrada;
    @FXML private TextArea txtProceso;

    @FXML
    public void ejecutar() {
        txtProceso.clear();

        String[] partes = txtEntrada.getText().split(",");
        int[] datos = new int[partes.length];

        for (int i = 0; i < partes.length; i++)
            datos[i] = Integer.parseInt(partes[i].trim());

        txtProceso.appendText("Entrada: \n");
        imprimirArreglo(datos);

        mergeSort(datos, 0, datos.length - 1);

        txtProceso.appendText("\nResultado final:\n");
        imprimirArreglo(datos);
    }

    private void mergeSort(int[] arr, int inicio, int fin) {
        if (inicio < fin) {
            int mid = (inicio + fin) / 2;

            txtProceso.appendText("\nDividiendo: ");
            imprimirRango(arr, inicio, fin);

            mergeSort(arr, inicio, mid);
            mergeSort(arr, mid + 1, fin);

            mezclar(arr, inicio, mid, fin);

            txtProceso.appendText("Mezcla: ");
            imprimirRango(arr, inicio, fin);
        }
    }

    private void mezclar(int[] arr, int inicio, int mid, int fin) {
        int[] temp = new int[fin - inicio + 1];
        int i = inicio, j = mid + 1, k = 0;

        while (i <= mid && j <= fin)
            temp[k++] = arr[i] < arr[j] ? arr[i++] : arr[j++];

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= fin) temp[k++] = arr[j++];

        System.arraycopy(temp, 0, arr, inicio, temp.length);
    }

    private void imprimirArreglo(int[] arr) {
        for (int n : arr) txtProceso.appendText(n + " ");
        txtProceso.appendText("\n");
    }

    private void imprimirRango(int[] arr, int i, int f) {
        for (int k = i; k <= f; k++) txtProceso.appendText(arr[k] + " ");
        txtProceso.appendText("\n");
    }
}