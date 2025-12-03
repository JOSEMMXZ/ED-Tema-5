package com.josephsystems.moemezclan_01;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class HelloController {

    @FXML private TextField txtNumeros;
    @FXML private HBox contenedorBarras;

    public void generar() {
        contenedorBarras.getChildren().clear();

        String[] partes = txtNumeros.getText().split(",");
        List<Integer> lista = new ArrayList<>();

        for (String p : partes) lista.add(Integer.parseInt(p.trim()));

        mostrarBarras(lista);
        List<Integer> ordenada = mezclaNatural(lista);

        mostrarBarras(ordenada);
    }

    private void mostrarBarras(List<Integer> lista) {
        contenedorBarras.getChildren().clear();
        for (int n : lista) {
            Rectangle r = new Rectangle(30, n * 4, Color.CORNFLOWERBLUE);
            contenedorBarras.getChildren().add(r);
        }
    }

    private List<Integer> mezclaNatural(List<Integer> arr) {
        while (true) {
            List<List<Integer>> runs = obtenerRuns(arr);
            if (runs.size() <= 1) break;

            List<Integer> nueva = new ArrayList<>();

            for (int i = 0; i < runs.size(); i += 2) {
                if (i + 1 < runs.size()) {
                    nueva.addAll(mezclar(runs.get(i), runs.get(i + 1)));
                } else {
                    nueva.addAll(runs.get(i));
                }
            }

            arr = nueva;
        }
        return arr;
    }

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
}