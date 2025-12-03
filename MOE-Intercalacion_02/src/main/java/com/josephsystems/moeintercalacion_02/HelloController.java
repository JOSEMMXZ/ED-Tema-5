package com.josephsystems.moeintercalacion_02;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;


public class HelloController {
    @FXML private TextField fileA;
    @FXML private TextField fileB;
    @FXML private TextField fileC;
    @FXML private TextArea output;


    @FXML
    protected void onIntercalar() {
        try {
            int[] A = parse(fileA.getText());
            int[] B = parse(fileB.getText());
            int[] C = parse(fileC.getText());


            int[] AB = merge(A, B);
            int[] ABC = merge(AB, C);


            output.setText("Intercalación final: " + arrayToString(ABC));
        } catch (Exception e) {
            output.setText("ERROR: Verifica los datos ingresados.");
        }
    }


    private int[] merge(int[] X, int[] Y) {
        int i=0,j=0,k=0;
        int[] res = new int[X.length + Y.length];
        while(i<X.length && j<Y.length)
            res[k++] = (X[i] <= Y[j]) ? X[i++] : Y[j++];
        while(i<X.length) res[k++] = X[i++];
        while(j<Y.length) res[k++] = Y[j++];
        return res;
    }


    private int[] parse(String t){
        String[] p = t.split(",");
        int[] arr = new int[p.length];
        for(int i=0;i<p.length;i++) arr[i] = Integer.parseInt(p[i].trim());
        return arr;
    }


    private String arrayToString(int[] arr){
        StringBuilder sb=new StringBuilder();
        for(int n:arr) sb.append(n+" ");
        return sb.toString();
    }
}
