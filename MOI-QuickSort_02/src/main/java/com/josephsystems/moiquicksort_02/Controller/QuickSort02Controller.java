package com.josephsystems.moiquicksort_02.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;

public class QuickSort02Controller {

    @FXML
    private TextField txtNumeros;

    @FXML
    private Label lblEstado;

    private ArrayList<String> pasos = new ArrayList<>();
    private int indexPaso = 0;

    @FXML
    private void generarPasos() {
        pasos.clear();
        indexPaso = 0;
        lblEstado.setText("");

        try {
            String[] parts = txtNumeros.getText().split(",");
            int[] arr = new int[parts.length];
            for (int i = 0; i < parts.length; i++)
                arr[i] = Integer.parseInt(parts[i].trim());

            quickSort(arr, 0, arr.length - 1);

            if (pasos.isEmpty()) {
                lblEstado.setText("Sin pasos.");
            } else {
                lblEstado.setText(pasos.get(0));
            }

        } catch (Exception e) {
            lblEstado.setText("Error en el formato.");
        }
    }

    @FXML
    private void siguientePaso() {
        if (pasos.isEmpty()) return;

        if (indexPaso < pasos.size() - 1) {
            indexPaso++;
        }
        lblEstado.setText(pasos.get(indexPaso));
    }

    private void quickSort(int[] arr, int low, int high) {
        pasos.add("Inicio: " + arrayToString(arr));

        if (low < high) {
            int p = partition(arr, low, high);
            pasos.add("Pivot colocado en índice " + p + ": " + arrayToString(arr));

            quickSort(arr, low, p - 1);
            quickSort(arr, p + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        pasos.add("Pivot: " + pivot);

        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
                pasos.add("Swap: " + arrayToString(arr));
            }
        }

        int temp = arr[i+1]; arr[i+1] = arr[high]; arr[high] = temp;
        pasos.add("Pivot Final: " + arrayToString(arr));
        return i + 1;
    }

    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int n : arr) sb.append(n).append(" ");
        return sb.toString();
    }
}
