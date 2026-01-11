package aerodynamicssweatherapp;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Random;

public class AeroDynamicssWeatherApp extends Application {

    private Label tempLabel;
    private Label conditionLabel;
    private ImageView weatherIcon;

    @Override
    public void start(Stage primaryStage) {
        // Title
        Label cityTitle = new Label("City Weather");
        cityTitle.setTextFill(Color.WHITE);
        cityTitle.setFont(Font.font("Arial", 28));
        cityTitle.setEffect(new DropShadow(5, Color.BLACK));

        // Input
        TextField cityInput = new TextField();
        cityInput.setPromptText("Enter city");
        cityInput.setFont(Font.font(14));
        cityInput.setMaxWidth(220);

        // Temperature & condition labels
        tempLabel = new Label("--°C");
        tempLabel.setTextFill(Color.CYAN);
        tempLabel.setFont(Font.font("Arial", 50));
        tempLabel.setEffect(new DropShadow(5, Color.BLACK));

        conditionLabel = new Label("No data");
        conditionLabel.setTextFill(Color.WHITE);
        conditionLabel.setFont(Font.font(20));
        conditionLabel.setEffect(new DropShadow(3, Color.BLACK));

        // Weather icon
        weatherIcon = new ImageView();
        weatherIcon.setFitHeight(80);
        weatherIcon.setFitWidth(80);

        // Refresh button
        Button refreshBtn = new Button("Refresh");
        refreshBtn.setStyle(
                "-fx-background-color: linear-gradient(#ff7b00, #ff4a00);" +
                "-fx-text-fill: white; -fx-font-weight: bold; -fx-background-radius: 15;"
        );
        refreshBtn.setOnAction(e -> updateWeather(cityInput.getText()));

        // Layout
        VBox root = new VBox(15, cityTitle, cityInput, tempLabel, conditionLabel, weatherIcon, refreshBtn);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #0b1b3f, #0e274f); -fx-padding: 30px;");

        Scene scene = new Scene(root, 350, 500);

        primaryStage.setTitle("Weather App");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Initial animation
        playEntranceAnimation(cityTitle, tempLabel, conditionLabel, weatherIcon, refreshBtn);
    }

    private void updateWeather(String city) {
        if (city == null || city.isEmpty()) {
            tempLabel.setText("--°C");
            conditionLabel.setText("No data");
            weatherIcon.setImage(null);
            return;
        }

        Random random = new Random(city.hashCode());
        int temp = random.nextInt(35);

        String[] conditions = {"Sunny", "Cloudy", "Rainy", "Windy", "Snowy"};
        String condition = conditions[random.nextInt(conditions.length)];

        tempLabel.setText(temp + "°C");
        conditionLabel.setText(condition);

        // Set icon based on condition
        String iconPath = "/aerodynamicsweatherapp/resources/icons/" + condition.toLowerCase() + ".png";
        Image image = new Image(getClass().getResourceAsStream(iconPath));
        weatherIcon.setImage(image);

        // Animate update
        playUpdateAnimation(tempLabel, conditionLabel, weatherIcon);
    }

    private void playEntranceAnimation(Label title, Label temp, Label condition, ImageView icon, Button btn) {
        TranslateTransition tt1 = new TranslateTransition(Duration.seconds(1), title);
        tt1.setFromY(-100);
        tt1.setToY(0);

        TranslateTransition tt2 = new TranslateTransition(Duration.seconds(1), temp);
        tt2.setFromX(-400);
        tt2.setToX(0);

        TranslateTransition tt3 = new TranslateTransition(Duration.seconds(1), condition);
        tt3.setFromX(400);
        tt3.setToX(0);

        TranslateTransition ttIcon = new TranslateTransition(Duration.seconds(1), icon);
        ttIcon.setFromY(-100);
        ttIcon.setToY(0);

        FadeTransition ftBtn = new FadeTransition(Duration.seconds(2), btn);
        ftBtn.setFromValue(0);
        ftBtn.setToValue(1);

        tt1.play();
        tt2.play();
        tt3.play();
        ttIcon.play();
        ftBtn.play();
    }

    private void playUpdateAnimation(Label temp, Label condition, ImageView icon) {
        FadeTransition ftTemp = new FadeTransition(Duration.seconds(0.5), temp);
        ftTemp.setFromValue(0.2);
        ftTemp.setToValue(1);
        ftTemp.play();

        FadeTransition ftCond = new FadeTransition(Duration.seconds(0.5), condition);
        ftCond.setFromValue(0.2);
        ftCond.setToValue(1);
        ftCond.play();

        FadeTransition ftIcon = new FadeTransition(Duration.seconds(0.5), icon);
        ftIcon.setFromValue(0.2);
        ftIcon.setToValue(1);
        ftIcon.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
