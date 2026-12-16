package com.example.temperature;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class TemperatureApp extends Application {

    @Override
    public void start(Stage stage) {
        Label title = new Label("華氏轉攝氏");
        Label inputLabel = new Label("請輸入華氏溫度（°F）：");
        TextField input = new TextField();
        input.setPromptText("例如：77");
        input.setMaxWidth(180);

        Button button = new Button("開始轉換");
        Label result = new Label("攝氏溫度：");
        Label feeling = new Label("舒適程度：");

        button.setOnAction(e -> {
            try {
                double f = Double.parseDouble(input.getText().trim());
                double c = (f - 32) * 5.0 / 9.0;

                result.setText(String.format("攝氏溫度：%.1f°C", c));

                // 本程式以 20°C 至 26°C 作為簡單的舒適範圍
                if (c < 20) {
                    feeling.setText("舒適程度：偏冷");
                } else if (c <= 26) {
                    feeling.setText("舒適程度：舒適");
                } else {
                    feeling.setText("舒適程度：偏熱");
                }
            } catch (NumberFormatException ex) {
                result.setText("攝氏溫度：");
                feeling.setText("請輸入正確的數字！");
            }
        });

        VBox root = new VBox(12, title, inputLabel, input, button, result, feeling);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        stage.setTitle("溫度轉換程式");
        stage.setScene(new Scene(root, 320, 280));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
