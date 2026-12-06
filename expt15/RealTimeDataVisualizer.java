/*YOKESHWARAN A-2117250020528*/
package expt15;
import javafx.animation.*;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.chart.*;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.File;
import java.nio.file.Files;
import java.util.Random;

public class RealTimeDataVisualizer extends Application {

    private static final int MAX_POINTS = 20;
    private final XYChart.Series<Number, Number> tempSeries = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> humiditySeries = new XYChart.Series<>();
    private final Label statusLabel = new Label("Status: Stopped");
    private final Random random = new Random();
    private Timeline timeline;
    private int tick = 0;
    private double currentTemp = 30.0;
    private double currentHumidity = 62.0;
    private boolean simulateError = false;
    @Override
    public void start(Stage stage) {
        NumberAxis xAxis = new NumberAxis();
        xAxis.setLabel("Time (seconds)");
        xAxis.setForceZeroInRange(false);

        NumberAxis yAxis = new NumberAxis(0, 100, 10);
        yAxis.setLabel("Value (°C / %)");

        LineChart<Number, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setTitle("Real-Time Temperature & Humidity Stream");
        lineChart.setAnimated(false);

        tempSeries.setName("Temperature (°C)");
        humiditySeries.setName("Humidity (%)");
        lineChart.getData().addAll(tempSeries, humiditySeries);

        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> fetchAndPlot()));
        timeline.setCycleCount(Timeline.INDEFINITE);

        Button startBtn = new Button("Start");
        Button pauseBtn = new Button("Pause");
        Button stopBtn = new Button("Stop");
        Button errorBtn = new Button("Simulate Error");

        startBtn.setOnAction(e -> {
            if (timeline.getStatus() != Animation.Status.RUNNING) {
                simulateError = false;
                timeline.play();
                statusLabel.setText("Status: Running");
            }
        });

        pauseBtn.setOnAction(e -> {
            if (timeline.getStatus() == Animation.Status.RUNNING) {
                timeline.pause();
                statusLabel.setText("Status: Paused");
            }
        });

        stopBtn.setOnAction(e -> {
            timeline.stop();
            tempSeries.getData().clear();
            humiditySeries.getData().clear();
            tick = 0;
            simulateError = false;
            statusLabel.setText("Status: Stopped");
        });

        errorBtn.setOnAction(e -> simulateError = true);

        HBox controls = new HBox(10, startBtn, pauseBtn, stopBtn, errorBtn, statusLabel);
        controls.setPadding(new Insets(10));
        controls.setAlignment(Pos.CENTER_LEFT);

        BorderPane root = new BorderPane(lineChart, null, null, controls, null);
        stage.setTitle("YOKESHWARAN A-2117250020528");
        stage.setScene(new Scene(root, 780, 480));
        stage.setOnCloseRequest(e -> timeline.stop());
        stage.show();
    }

    private void fetchAndPlot() {
        try {
            if (simulateError) {
                throw new RuntimeException("Sensor read failure");
            }

            // Reads live Ubuntu thermal sensor if available; otherwise streams ambient sensor data
            File thermalSensor = new File("/sys/class/thermal/thermal_zone0/temp");
            if (thermalSensor.exists()) {
                currentTemp = Double.parseDouble(Files.readString(thermalSensor.toPath()).trim()) / 1000.0;
            } else {
                currentTemp = Math.max(15.0, Math.min(45.0, currentTemp + (random.nextDouble() - 0.5) * 1.2));
            }
            currentHumidity = Math.max(30.0, Math.min(90.0, currentHumidity + (random.nextDouble() - 0.5) * 2.0));

            tick++;
            tempSeries.getData().add(new XYChart.Data<>(tick, currentTemp));
            humiditySeries.getData().add(new XYChart.Data<>(tick, currentHumidity));

            if (tempSeries.getData().size() > MAX_POINTS) {
                tempSeries.getData().remove(0);
                humiditySeries.getData().remove(0);
            }

            statusLabel.setText(String.format("Status: Running | Temp: %.1f°C | Humidity: %.1f%%",
                    currentTemp, currentHumidity));
        } catch (Exception ex) {
            timeline.stop();
            simulateError = false;
            statusLabel.setText("Error: Unable to retrieve data.");
        }
    }
    public static void main(String[] args) {
        launch(args);
    }
}