package com.josephsystems.moiradix_02;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class ControllerRadix2 {

    @FXML private TextField txtNumeros;
    @FXML private HBox contenedorBarras;
    @FXML private Text txtPaso;

    private int[] arr;
    private int max;
    private int exp;
    private int pasoActual = 0;

    public void btnOrdenarPaso() {
        String[] partes = txtNumeros.getText().split(",");
        arr = new int[partes.length];

        for (int i = 0; i < partes.length; i++)
            arr[i] = Integer.parseInt(partes[i].trim());

        max = getMax(arr);
        exp = 1;
        pasoActual = 1;

        txtPaso.setText("Paso 1: Analizando dígito de unidades");
        mostrarBarras(arr);

        ejecutarPaso();
    }

    private void ejecutarPaso() {
        if (max / exp == 0) {
            txtPaso.setText("Ordenamiento finalizado ✔");
            mostrarBarras(arr);
            return;
        }

        countingSort(arr, exp);
        mostrarBarras(arr);

        PauseTransition pausa = new PauseTransition(Duration.seconds(1.5));
        int expLocal = exp;
        pausa.setOnFinished(e -> {
            exp *= 10;
            pasoActual++;
            txtPaso.setText("Paso " + pasoActual + ": Analizando dígito " + expLocal);
            ejecutarPaso();
        });
        pausa.play();
    }

    private void mostrarBarras(int[] arr) {
        contenedorBarras.getChildren().clear();
        for (int n : arr) {
            VBox v = new VBox(5);
            v.setStyle("-fx-alignment: BOTTOM_CENTER;");

            Rectangle r = new Rectangle(40, n * 2);
            r.setStyle("-fx-fill:#f77f00; -fx-stroke:white; -fx-stroke-width:2;");

            Text t = new Text(String.valueOf(n));
            t.setStyle("-fx-fill:white; -fx-font-size:14; -fx-font-weight:bold;");

            v.getChildren().addAll(r, t);
            contenedorBarras.getChildren().add(v);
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