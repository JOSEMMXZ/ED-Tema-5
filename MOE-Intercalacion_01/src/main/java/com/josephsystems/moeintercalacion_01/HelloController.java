package com.josephsystems.moeintercalacion_01;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;


public class HelloController {


    @FXML private TextField listA;
    @FXML private TextField listB;
    @FXML private TextArea result;


    @FXML
    protected void onIntercalar() {
        try {
            int[] A = parseList(listA.getText());
            int[] B = parseList(listB.getText());


            StringBuilder proceso = new StringBuilder();
            int i = 0, j = 0;
            proceso.append("Proceso de Intercalación:\n");


            StringBuilder salida = new StringBuilder();


            while (i < A.length && j < B.length) {
                if (A[i] <= B[j]) {
                    proceso.append("Se toma de A: " + A[i] + "\n");
                    salida.append(A[i++] + " ");
                } else {
                    proceso.append("Se toma de B: " + B[j] + "\n");
                    salida.append(B[j++] + " ");
                }
            }


            while (i < A.length) {
                proceso.append("Resto A: " + A[i] + "\n");
                salida.append(A[i++] + " ");
            }


            while (j < B.length) {
                proceso.append("Resto B: " + B[j] + "\n");
                salida.append(B[j++] + " ");
            }


            proceso.append("\nResultado final: " + salida);
            result.setText(proceso.toString());


        } catch (Exception e) {
            result.setText("ERROR: Asegúrate de ingresar números separados por comas.");
        }
    }


    private int[] parseList(String text) {
        String[] parts = text.split(",");
        int[] arr = new int[parts.length];
        for (int i = 0; i < parts.length; i++) arr[i] = Integer.parseInt(parts[i].trim());
        return arr;
    }
}