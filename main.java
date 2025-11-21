import java.net.URL;
import javafx.animation.RotateTransition;
import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.property.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import javafx.scene.Group;
//public class Main {
    // Main.java


public class Main extends Application {

    // Simulated weather properties (would be replaced by real API integration)
    private final StringProperty city = new SimpleStringProperty("Addis Ababa");
    private final IntegerProperty temperature = new SimpleIntegerProperty(23); // Celsius
    private final StringProperty condition = new SimpleStringProperty("Partly Cloudy");
    private final IntegerProperty windSpeed = new SimpleIntegerProperty(12); // knots
    private final StringProperty windDirection = new SimpleStringProperty("NW");
    private final DoubleProperty visibilityKm = new SimpleDoubleProperty(10.0);
    private final StringProperty flightCondition = new SimpleStringProperty("Good");
    private final StringProperty lastUpdated = new SimpleStringProperty("");

    private final Random rng = new Random();

    @Override
    public void start(Stage primaryStage) {
        // Root BorderPane
        BorderPane root = new BorderPane();
        root.getStyleClass().add("root-pane");

        // TOP: City Name
        Label cityLabel = new Label();
        cityLabel.textProperty().bind(Bindings.createStringBinding(
                () -> city.get(), city));
        cityLabel.getStyleClass().add("city-label");

        HBox topBox = new HBox(cityLabel);
        topBox.setAlignment(Pos.CENTER_LEFT);
        topBox.setPadding(new Insets(12));
        topBox.getStyleClass().add("top-box");
        root.setTop(topBox);

        // CENTER: Main content
        HBox centerBox = new HBox();
        centerBox.setSpacing(24);
        centerBox.setPadding(new Insets(10));
        centerBox.setAlignment(Pos.CENTER_LEFT);

        // Left: Temperature and condition
        VBox leftCenter = new VBox();
        leftCenter.setAlignment(Pos.CENTER_LEFT);
        leftCenter.setSpacing(6);

        Label tempLabel = new Label();
        tempLabel.textProperty().bind(Bindings.createStringBinding(
                () -> String.format("%d°C", temperature.get()), temperature));
        tempLabel.getStyleClass().add("temp-label");

        Label condLabel = new Label();
        condLabel.textProperty().bind(condition);
        condLabel.getStyleClass().add("cond-label");

        leftCenter.getChildren().addAll(tempLabel, condLabel);

        // Right: Aircraft / Compass shape + flight metrics
        VBox rightCenter = new VBox();
        rightCenter.setSpacing(10);
        rightCenter.setAlignment(Pos.CENTER);

        // Compass circle
        Group compassGroup = createCompass();
        compassGroup.getStyleClass().add("compass-group");

        // Rotate animation to simulate active telemetry
        RotateTransition rt = new RotateTransition(Duration.seconds(4), compassGroup);
        rt.setByAngle(360);
        rt.setCycleCount(RotateTransition.INDEFINITE);
        rt.setAutoReverse(false);
        rt.play();

        // Wind, visibility, flight condition
        Label windLabel = new Label();
        windLabel.getStyleClass().add("metric-label");
        windLabel.textProperty().bind(Bindings.createStringBinding(
                () -> String.format("Wind: %d kt %s", windSpeed.get(), windDirection.get()), windSpeed, windDirection));

        Label visLabel = new Label();
        visLabel.getStyleClass().add("metric-label");
        visLabel.textProperty().bind(Bindings.createStringBinding(
                () -> String.format("Visibility: %.1f km", visibilityKm.get()), visibilityKm));

        Label flightCondLabel = new Label();
        flightCondLabel.getStyleClass().add("flight-indicator");
        flightCondLabel.textProperty().bind(Bindings.createStringBinding(
                () -> "Flight Conditions: " + flightCondition.get(), flightCondition));

        rightCenter.getChildren().addAll(compassGroup, windLabel, visLabel, flightCondLabel);

        // Put center pieces together
        centerBox.getChildren().addAll(leftCenter, rightCenter);
        HBox.setHgrow(leftCenter, Priority.ALWAYS);
        root.setCenter(centerBox);

        // BOTTOM: Forecast and controls
        VBox bottomBox = new VBox();
        bottomBox.setSpacing(8);
        bottomBox.setPadding(new Insets(8));
        bottomBox.getStyleClass().add("bottom-box");

        HBox forecastBox = new HBox();
        forecastBox.setSpacing(12);
        forecastBox.setAlignment(Pos.CENTER_LEFT);
        forecastBox.getStyleClass().add("forecast-box");

        // Create three-day forecast items (simulated)
        forecastBox.getChildren().addAll(
                createForecastItem("Mon", 25, 15, "S"),
                createForecastItem("Tue", 24, 14, "C"),
                createForecastItem("Wed", 27, 16, "S")
        );

        // Controls
        HBox controls = new HBox();
        controls.setSpacing(8);
        controls.setAlignment(Pos.CENTER_LEFT);

        TextField cityField = new TextField();
        cityField.setPromptText("Enter city");
        cityField.getStyleClass().add("city-field");
        // bind field to property on Enter (or refresh)
        cityField.textProperty().addListener((obs, oldV, newV) -> {
            // we do not overwrite city property until user presses Refresh
        });

        Button refreshBtn = new Button("Refresh");
        refreshBtn.getStyleClass().add("refresh-button");

        // Disable refresh when city field is empty
        refreshBtn.disableProperty().bind(cityField.textProperty().isEmpty());

        // On refresh, update city and simulate new weather
        refreshBtn.setOnAction(e -> {
            city.set(cityField.getText());
            randomizeWeather();
            lastUpdated.set(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
        });

        Label lastUpdateLabel = new Label();
        lastUpdateLabel.getStyleClass().add("last-update");
        lastUpdateLabel.textProperty().bind(Bindings.createStringBinding(
                () -> "Last update: " + (lastUpdated.get().isEmpty() ? "N/A" : lastUpdated.get()), lastUpdated));

        controls.getChildren().addAll(cityField, refreshBtn, lastUpdateLabel);

        bottomBox.getChildren().addAll(forecastBox, controls);
        root.setBottom(bottomBox);

        // Scene & CSS
        Scene scene = new Scene(root, 700, 380);
       // scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
       URL cssURL = getClass().getResource("/css/style.css");

        // Bind visual style for flight conditions colorization
        flightCondition.addListener((obs, oldV, newV) -> {
            flightCondLabel.getStyleClass().removeAll("cond-good", "cond-marginal", "cond-poor");
            switch (newV) {
                case "Good": flightCondLabel.getStyleClass().add("cond-good"); break;
                case "Marginal": flightCondLabel.getStyleClass().add("cond-marginal"); break;
                case "Poor": flightCondLabel.getStyleClass().add("cond-poor"); break;
            }
        });
        // Initialize flight condition style
        flightCondition.set(flightCondition.get());

        primaryStage.setTitle("Aero Dynamics — Branded Weather Widget");
        primaryStage.setScene(scene);
        primaryStage.show();

        // initial simulated update
        lastUpdated.set(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
    }

    private void randomizeWeather() {
        // Randomize some metrics to simulate refresh
        int t = 18 + rng.nextInt(15);
        temperature.set(t);
        String[] conds = {"Clear", "Partly Cloudy", "Overcast", "Showers"};
        condition.set(conds[rng.nextInt(conds.length)]);
        windSpeed.set(5 + rng.nextInt(30));
        String[] dirs = {"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
        windDirection.set(dirs[rng.nextInt(dirs.length)]);
        visibilityKm.set(2.0 + rng.nextDouble() * 18.0);

        // Flight condition heuristics
        if (visibilityKm.get() >= 8.0 && windSpeed.get() < 20) {
            flightCondition.set("Good");
        } else if (visibilityKm.get() >= 4.0 && windSpeed.get() < 30) {
            flightCondition.set("Marginal");
        } else {
            flightCondition.set("Poor");
        }
    }

    private VBox createForecastItem(String day, int high, int low, String iconCode) {
        VBox v = new VBox();
        v.setAlignment(Pos.CENTER);
        v.setSpacing(4);
        v.getStyleClass().add("forecast-item");

        Label dayLabel = new Label(day);
        dayLabel.getStyleClass().add("forecast-day");

        Label icon = new Label(iconCode); // placeholder icon
        icon.getStyleClass().add("forecast-icon");

        Label temps = new Label(String.format("%d°C / %d°C", high, low));
        temps.getStyleClass().add("forecast-temps");

        v.getChildren().addAll(dayLabel, icon, temps);
        return v;
    }

    private Group createCompass() {
        Circle outer = new Circle(60);
        outer.setStroke(Color.web("#BFC7CF"));
        outer.setStrokeWidth(3);
        outer.setFill(Color.TRANSPARENT);
        outer.getStyleClass().add("compass-outer");

        // N mark
        Label n = new Label("N");
        n.setTranslateY(-70);
        n.getStyleClass().add("compass-label");

        // Simple aircraft icon (triangle)
        Polygon aircraft = new Polygon(
                0.0, -10.0,
                6.0, 20.0,
                -6.0, 20.0
        );
        aircraft.getStyleClass().add("aircraft-shape");

        // Altimeter-like needle
        Line needle = new Line(0, 0, 0, -45);
        needle.setStrokeWidth(3);
        needle.getStyleClass().add("needle");

        Group g = new Group(outer, aircraft, needle, n);
        g.setTranslateX(0);
        g.setTranslateY(0);

        return g;
    }

    public static void main(String[] args) {
        launch(args);
    }
}

    


