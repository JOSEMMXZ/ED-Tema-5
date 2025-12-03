package com.josephsystems.moburbuja_03;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class BubbleController {

    @FXML
    private TextField txtNumero;
    @FXML
    private ListView<Integer> listaNumeros;
    @FXML
    private TextArea txtSalida;

    @FXML
    private void agregarNumero() {
        try {
            int n = Integer.parseInt(txtNumero.getText());
            listaNumeros.getItems().add(n);
            txtNumero.clear();
        } catch (NumberFormatException e) {
            txtSalida.appendText("❌ Ingresa un número válido\n");
        }
    }

    @FXML
    private void ordenar() {
        var datos = listaNumeros.getItems();

        if (datos.isEmpty()) {
            txtSalida.appendText("⚠️ No hay números para ordenar.\n");
            return;
        }

        txtSalida.clear();
        txtSalida.appendText("🔵 Iniciando Bubble Sort...\n");

        for (int i = 0; i < datos.size() - 1; i++) {
            for (int j = 0; j < datos.size() - i - 1; j++) {

                if (datos.get(j) > datos.get(j + 1)) {
                    int temp = datos.get(j);
                    datos.set(j, datos.get(j + 1));
                    datos.set(j + 1, temp);

                    txtSalida.appendText("🔁 Intercambio: " + datos + "\n");
                }
            }
        }

        txtSalida.appendText("✅ Ordenamiento terminado: " + datos + "\n");

        // ⬅️ ESTA ES LA LÍNEA QUE LIMPIA LA LISTA DESPUÉS DE ORDENAR
        listaNumeros.getItems().clear();

        txtSalida.appendText("🧹 Lista limpiada. Puedes ingresar nuevos números.\n");
    }
}