package com.josephsystems.moburbuja_02.Entity;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.layout.StackPane;

public class Bubble {
    private int number;
    private StackPane bubblePane;
    private Circle circle;
    private Text label;

    public Bubble(int number, double x, double y) {
        this.number = number;
        circle = new Circle(30, Color.LIGHTBLUE);
        label = new Text(String.valueOf(number));
        label.setFont(Font.font(18));
        bubblePane = new StackPane(circle, label);
        bubblePane.setLayoutX(x);
        bubblePane.setLayoutY(y);
    }

    public int getNumber() {
        return number;
    }

    public Circle getCircle() {
        // devolvemos el círculo con el texto como un solo nodo
        // (para simplicidad lo usamos como círculo principal)
        return circle;
    }
}
