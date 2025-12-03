package com.josephsystems.moemezclan_02;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class HelloController {

    @FXML private Label lblArchivo;
    @FXML private TextArea txtOriginal;
    @FXML private TextArea txtRuns;
    @FXML private TextArea txtResultado;

    private List<Integer> datos = new ArrayList<>();

    public void cargarArchivo() {
        FileChooser fc = new FileChooser();
        fc.setTitle("Seleccionar archivo de números");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos de texto", "*.txt"));

        File archivo = fc.showOpenDialog(null);
        if (archivo == null) return;

        lblArchivo.setText("Archivo cargado: " + archivo.getName());
        leerArchivo(archivo);
    }

    private void leerArchivo(File archivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

            String linea = br.readLine();
            if (linea == null) return;

            datos.clear();
            String[] partes = linea.split("[, ]+");

            for (String p : partes) {
                datos.add(Integer.parseInt(p.trim()));
            }

            txtOriginal.setText(datos.toString());

        } catch (Exception e) {
            txtOriginal.setText("Error al leer archivo.");
        }
    }

    public void ordenar() {
        if (datos.isEmpty()) return;

        StringBuilder sbRuns = new StringBuilder();

        List<Integer> arr = new ArrayList<>(datos);

        while (true) {
            List<List<Integer>> runs = obtenerRuns(arr);
            sbRuns.append("Runs detectados:\n").append(runs).append("\n\n");

            if (runs.size() <= 1) break;

            List<Integer> nueva = new ArrayList<>();
            for (int i = 0; i < runs.size(); i += 2) {
                if (i + 1 < runs.size())
                    nueva.addAll(mezclar(runs.get(i), runs.get(i + 1)));
                else
                    nueva.addAll(runs.get(i));
            }

            arr = nueva;
        }

        txtRuns.setText(sbRuns.toString());
        txtResultado.setText(arr.toString());

        guardarResultado(arr);
    }

    private void guardarResultado(List<Integer> arr) {
        try (PrintWriter pw = new PrintWriter(new FileWriter("resultado.txt"))) {
            for (int n : arr) pw.print(n + " ");
        } catch (IOException e) {
            txtResultado.appendText("\nError al crear archivo resultado.txt");
        }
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