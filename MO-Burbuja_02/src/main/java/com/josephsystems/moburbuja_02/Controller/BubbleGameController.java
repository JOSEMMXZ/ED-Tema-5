package com.josephsystems.moburbuja_02.Controller;

import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

import java.util.*;

public class BubbleGameController {

    @FXML
    private AnchorPane paneGame;
    @FXML
    private Button btnStart;
    @FXML
    private Label lblStatus;

    private List<Circle> bubbles = new ArrayList<>();
    private List<Integer> values = new ArrayList<>();
    private int nextExpected = 1;

    @FXML
    public void initialize() {
        btnStart.setOnAction(e -> generateBubbles());
    }

    private void generateBubbles() {
        paneGame.getChildren().clear();
        bubbles.clear();
        values.clear();
        lblStatus.setText("Haz clic en las burbujas en orden ascendente");

        // Genera 6 valores aleatorios entre 1 y 20
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            int val = random.nextInt(20) + 1;
            values.add(val);
        }

        // Crea las burbujas
        for (int i = 0; i < values.size(); i++) {
            int value = values.get(i);

            Circle bubble = new Circle(30, Color.web("#ffb6c1"));
            double x = 80 + i * 100;
            double y = 200 + random.nextInt(60) - 30;

            bubble.setCenterX(x);
            bubble.setCenterY(y);

            Label number = new Label(String.valueOf(value));
            number.setTextFill(Color.web("#333"));
            number.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
            number.setLayoutX(x - 8);
            number.setLayoutY(y - 10);

            bubble.setOnMouseClicked(e -> handleClick(bubble, value, number));

            paneGame.getChildren().addAll(bubble, number);
            bubbles.add(bubble);

            // Animación inicial (rebote)
            TranslateTransition tt = new TranslateTransition(Duration.seconds(0.5 + Math.random()), bubble);
            tt.setByY(-15);
            tt.setAutoReverse(true);
            tt.setCycleCount(4);
            tt.play();
        }

        nextExpected = Collections.min(values); // Empieza con el menor valor
    }

    private void handleClick(Circle bubble, int value, Label number) {
        if (value == nextExpected) {
            bubble.setFill(Color.LIGHTGREEN);
            bubble.setDisable(true);
            number.setTextFill(Color.DARKGREEN);

            nextExpected = findNextValue(value);

            if (nextExpected == -1) {
                lblStatus.setText("🎉 ¡Ganaste! Todas las burbujas están en orden.");
            } else {
                lblStatus.setText("Bien 👍 Ahora busca el número " + nextExpected);
            }

            // Animación cuando aciertas
            TranslateTransition tt = new TranslateTransition(Duration.seconds(0.3), bubble);
            tt.setByY(-20);
            tt.setAutoReverse(true);
            tt.setCycleCount(2);
            tt.play();

        } else {
            bubble.setFill(Color.ORANGERED);
            lblStatus.setText("😅 Ese no era, intenta otra vez (busca el " + nextExpected + ")");
        }
    }

    private int findNextValue(int current) {
        // Encuentra el siguiente número mayor al actual
        List<Integer> remaining = new ArrayList<>(values);
        remaining.removeIf(v -> v <= current);
        if (remaining.isEmpty()) return -1;
        return Collections.min(remaining);
    }
}
