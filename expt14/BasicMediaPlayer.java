/*YOKESHWARAN A-2117250020528*/
package expt14;
import javafx.application.Application;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.media.*;
import javafx.stage.*;
import javafx.util.Duration;
import java.io.File;
public class BasicMediaPlayer extends Application {
    private MediaPlayer player;
    private MediaView mediaView = new MediaView();
    private TextField pathField = new TextField();
    private Slider slider = new Slider(0, 100, 0);
    private Label timeLabel = new Label("0:00"), totalLabel = new Label("0:00"), statusLabel = new Label("Status: Stopped");
    @Override
    public void start(Stage stage) {
        pathField.setPromptText("Enter media file path or click Browse...");
        HBox.setHgrow(pathField, Priority.ALWAYS);
        HBox.setHgrow(slider, Priority.ALWAYS);

        Button browseBtn = new Button("Browse"), loadBtn = new Button("Load");
        Button playBtn = new Button("Play"), pauseBtn = new Button("Pause"), stopBtn = new Button("Stop");

        HBox topBar = new HBox(8, pathField, browseBtn, loadBtn);
        topBar.setPadding(new Insets(10));

        StackPane videoPane = new StackPane(mediaView);
        videoPane.setStyle("-fx-background-color: #1e1e1e;");
        mediaView.setPreserveRatio(true);
        mediaView.fitWidthProperty().bind(videoPane.widthProperty());
        mediaView.fitHeightProperty().bind(videoPane.heightProperty());

        HBox progressBox = new HBox(8, timeLabel, slider, totalLabel);
        progressBox.setAlignment(Pos.CENTER);

        HBox controls = new HBox(10, playBtn, pauseBtn, stopBtn, statusLabel);
        controls.setAlignment(Pos.CENTER_LEFT);

        VBox bottomBar = new VBox(8, progressBox, controls);
        bottomBar.setPadding(new Insets(10));

        browseBtn.setOnAction(e -> {
            FileChooser fc = new FileChooser();
            fc.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Media Files", "*.mp4", "*.mp3", "*.wav", "*.m4a", "*.aac"),
                new FileChooser.ExtensionFilter("All Files", "*.*"));
            File file = fc.showOpenDialog(stage);
            if (file != null) {
                pathField.setText(file.getAbsolutePath());
                loadMedia(file.getAbsolutePath());
            }
        });

        loadBtn.setOnAction(e -> loadMedia(pathField.getText().trim()));
        playBtn.setOnAction(e -> {
            if (player == null && !pathField.getText().trim().isEmpty()) loadMedia(pathField.getText().trim());
            if (player != null) player.play();
        });
        pauseBtn.setOnAction(e -> {
            if (player != null && player.getStatus() == MediaPlayer.Status.PLAYING) player.pause();
        });
        stopBtn.setOnAction(e -> {
            if (player != null) {
                player.stop();
                slider.setValue(0);
                timeLabel.setText("0:00");
            }
        });

        slider.setOnMousePressed(e -> seek());
        slider.setOnMouseReleased(e -> seek());
        slider.setOnMouseDragged(e -> {
            if (player != null) timeLabel.setText(formatTime(Duration.seconds(slider.getValue())));
        });

        BorderPane root = new BorderPane(videoPane, topBar, null, bottomBar, null);
        stage.setTitle("YOKESHWARAN A - 2117250020528");
        stage.setScene(new Scene(root, 720, 480));
        stage.setOnCloseRequest(e -> { if (player != null) player.dispose(); });
        stage.show();
    }
    private void loadMedia(String path) {
        if (player != null) {
            player.stop();
            player.dispose();
            player = null;
            mediaView.setMediaPlayer(null);
        }
        slider.setValue(0);
        timeLabel.setText("0:00");
        totalLabel.setText("0:00");

        File file = new File(path);
        if (path.isEmpty() || !file.exists() || !file.isFile()) {
            statusLabel.setText("Error: Unable to load media file.");
            return;
        }

        try {
            Media media = new Media(file.toURI().toString());
            player = new MediaPlayer(media);
            mediaView.setMediaPlayer(player);

            Runnable onError = () -> {
                statusLabel.setText("Error: Unable to load media file.");
                if (player != null) { player.dispose(); player = null; mediaView.setMediaPlayer(null); }
            };
            media.setOnError(onError);
            player.setOnError(onError);

            player.setOnReady(() -> {
                Duration total = player.getTotalDuration();
                if (total != null && !total.isUnknown() && total.toSeconds() > 0) {
                    slider.setMax(total.toSeconds());
                    totalLabel.setText(formatTime(total));
                }
                statusLabel.setText("Status: Ready");
            });

            player.statusProperty().addListener((obs, oldS, newS) -> {
                if (newS == MediaPlayer.Status.HALTED) statusLabel.setText("Error: Unable to load media file.");
                else if (newS != null) statusLabel.setText("Status: " + newS.name().charAt(0) + newS.name().substring(1).toLowerCase());
            });

            player.currentTimeProperty().addListener((obs, oldT, newT) -> {
                if (newT != null && !slider.isValueChanging()) {
                    slider.setValue(newT.toSeconds());
                    timeLabel.setText(formatTime(newT));
                }
            });

            player.setOnEndOfMedia(() -> { player.stop(); slider.setValue(0); timeLabel.setText("0:00"); });
        } catch (Exception e) {
            statusLabel.setText("Error: Unable to load media file.");
        }
    }
    private void seek() {
        if (player != null) {
            Duration target = Duration.seconds(slider.getValue());
            player.seek(target);
            timeLabel.setText(formatTime(target));
        }
    }
    private String formatTime(Duration d) {
        if (d == null || d.isUnknown() || d.lessThanOrEqualTo(Duration.ZERO)) return "0:00";
        int s = (int) d.toSeconds(), h = s / 3600, m = (s % 3600) / 60, sec = s % 60;
        return h > 0 ? String.format("%d:%02d:%02d", h, m, sec) : String.format("%d:%02d", m, sec);
    }
    public static void main(String[] args) { launch(args); }
}