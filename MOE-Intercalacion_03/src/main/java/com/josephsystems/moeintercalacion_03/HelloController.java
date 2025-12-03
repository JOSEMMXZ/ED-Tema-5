package com.josephsystems.moeintercalacion_03;

import javafx.fxml.FXML;


public class HelloController {


    @FXML private TextField listA;
    @FXML private TextField listB;
    @FXML private HBox boxA;
    @FXML private HBox boxB;
    @FXML private HBox boxFinal;


    @FXML
    protected void onMostrar() {
        int[] A = parse(listA.getText());
        int[] B = parse(listB.getText());
        boxA.getChildren().clear();
        boxB.getChildren().clear();
        drawBars(boxA, A);
        drawBars(boxB, B);
    }


    @FXML
    protected void onIntercalar() {
        int[] A = parse(listA.getText());
        int[] B = parse(listB.getText());
        int[] R = merge(A, B);
        boxFinal.getChildren().clear();
        drawBars(boxFinal, R);
    }


    private int[] merge(int[] A, int[] B){
        int i=0,j=0,k=0;
        int[] R = new int[A.length + B.length];
        while(i<A.length && j<B.length)
            R[k++] = (A[i] <= B[j]) ? A[i++] : B[j++];
        while(i<A.length) R[k++] = A[i++];
        while(j<B.length) R[k++] = B[j++];
        return R;
    }


    private void drawBars(HBox box, int[] arr){
        for(int n: arr){
            Rectangle r = new Rectangle(30, n * 3, Color.CORNFLOWERBLUE);
            Text t = new Text(String.valueOf(n));
            VBox bar = new VBox(r, t);
            bar.setSpacing(5);
            box.getChildren().add(bar);
        }
    }


    private int[] parse(String t){
        String[] p = t.split(",");
        int[] arr = new int[p.length];
        for(int i=0;i<p.length;i++) arr[i] = Integer.parseInt(p[i].trim());
        return arr;
    }
}