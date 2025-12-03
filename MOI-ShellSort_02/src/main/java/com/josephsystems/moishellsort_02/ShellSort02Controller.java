package com.josephsystems.moishellsort_02;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class ShellSort02Controller {

    @FXML private TextField txtNumeros;
    @FXML private TextArea txtPaso;

    private int[] datos;
    private int gap, i, j;
    private boolean iniciado = false;

    @FXML
    public void cargarDatos() {
        String[] partes = txtNumeros.getText().split(",");
        datos = new int[partes.length];

        for (int k = 0; k < partes.length; k++)
            datos[k] = Integer.parseInt(partes[k].trim());

        gap = datos.length / 2;
        i = gap;

        txtPaso.setText("Datos cargados.\nGap inicial = " + gap + "\n");
        iniciado = true;
    }

    @FXML
    public void siguientePaso() {
        if (!iniciado) return;

        if (gap > 0) {
            if (i < datos.length) {
                int temp = datos[i];
                for (j = i; j >= gap && datos[j - gap] > temp; j -= gap) {
                    datos[j] = datos[j - gap];
                }
                datos[j] = temp;

                txtPaso.appendText("Paso:\nGap = " + gap + " → Estado: ");
                mostrarArreglo();
                i++;
            } else {
                gap /= 2;
                i = gap;
            }
        } else {
            txtPaso.appendText("\nOrdenamiento completado.");
        }
    }

    private void mostrarArreglo() {
        for (int n : datos)
            txtPaso.appendText(n + " ");
        txtPaso.appendText("\n\n");
    }
}