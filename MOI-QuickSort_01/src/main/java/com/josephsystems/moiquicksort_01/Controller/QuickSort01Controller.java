package com.josephsystems.moiquicksort_01.Controller;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

public class QuickSort01Controller {

        @FXML
        private TextField txtNumeros;

        @FXML
        private Label lblResultado;

        @FXML
        private void ordenar() {
            try {
                String input = txtNumeros.getText();
                String[] partes = input.split(",");
                int[] arr = new int[partes.length];

                for (int i = 0; i < partes.length; i++)
                    arr[i] = Integer.parseInt(partes[i].trim());

                quickSort(arr, 0, arr.length - 1);

                lblResultado.setText("Ordenado: " + arrayToString(arr));

            } catch (Exception e) {
                lblResultado.setText("Error: verifica los datos.");
            }
        }

        private void quickSort(int[] arr, int low, int high) {
            if (low < high) {
                int p = partition(arr, low, high);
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
                    int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
                }
            }

            int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
            return i + 1;
        }

        private String arrayToString(int[] arr) {
            StringBuilder sb = new StringBuilder();
            for (int n : arr) sb.append(n).append(" ");
            return sb.toString();
        }
    }