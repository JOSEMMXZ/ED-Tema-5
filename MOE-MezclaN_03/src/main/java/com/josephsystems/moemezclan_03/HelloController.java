package com.josephsystems.moemezclan_03;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HelloController {

    @FXML private TextField txtNumeros;
    @FXML private HBox contenedor;

    public void procesar() {

        contenedor.getChildren().clear();

        // 1. Obtener lista
        String[] partes = txtNumeros.getText().split(",");
        List<Integer> lista = new ArrayList<>();
        for (String p : partes) lista.add(Integer.parseInt(p.trim()));

        // 2. Obtener runs
        List<List<Integer>> runs = obtenerRuns(lista);

        // 3. Mostrar runs coloreados
        mostrarRuns(runs);

        // 4. Mezclar hasta ordenar
        List<Integer> ordenada = mezclarTotal(runs);

        // 5. Mostrar resultado
        mostrarResultado(ordenada);
    }

    // ------------------------------ MÉTODOS ------------------------------

    private List<List<Integer>> obtenerRuns(List<Integer> arr) {
        List<List<Integer>> runs = new ArrayList<>();
        List<Integer> actual = new ArrayList<>();
        actual.add(arr.get(0));

        for (int i = 1; i < arr.size(); i++) {
            if (arr.get(i) >= arr.get(i - 1)) {
                actual.add(arr.get(i));
            } else {
                runs.add(actual);
                actual = new ArrayList<>();
                actual.add(arr.get(i));
            }
        }

        runs.add(actual);
        return runs;
    }

    private void mostrarRuns(List<List<Integer>> runs) {
        contenedor.getChildren().clear();
        Random rnd = new Random();

        for (List<Integer> run : runs) {

            Color color = Color.color(rnd.nextDouble(), rnd.nextDouble(), rnd.nextDouble());

            for (int n : run) {
                Rectangle r = new Rectangle(35, n * 4, color);
                contenedor.getChildren().add(r);
            }
        }
    }

    private List<Integer> mezclarTotal(List<List<Integer>> runs) {

        while (runs.size() > 1) {

            List<List<Integer>> nueva = new ArrayList<>();

            for (int i = 0; i < runs.size(); i += 2) {
                if (i + 1 < runs.size())
                    nueva.add(mezclar(runs.get(i), runs.get(i + 1)));
                else
                    nueva.add(runs.get(i));
            }

            runs = nueva;
        }

        return runs.get(0);
    }

    private List<Integer> mezclar(List<Integer> a, List<Integer> b) {
        List<Integer> r = new ArrayList<>();
        int i = 0, j = 0;

        while (i < a.size() && j < b.size()) {
            if (a.get(i) <= b.get(j)) r.add(a.get(i++));
            else r.add(b.get(j++));
        }

        while (i < a.size()) r.add(a.get(i++));
        while (j < b.size()) r.add(b.get(j++));

        return r;
    }

    private void mostrarResultado(List<Integer> arr) {
        contenedor.getChildren().add(new Rectangle(15, 0, Color.TRANSPARENT)); // separador visual

        for (int n : arr) {
            Rectangle r = new Rectangle(35, n * 4, Color.LIMEGREEN);
            contenedor.getChildren().add(r);
        }
    }
}