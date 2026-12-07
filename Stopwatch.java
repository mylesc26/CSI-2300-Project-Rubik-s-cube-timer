package com.mycompany.rubiks_cube_scrambler;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

/**
 * JavaFX App
 */
public class Window extends Application {
    
    private boolean spaceHeld = false;

    @Override
    public void start(Stage stage) {

        Scramble scrambler = new Scramble();                      // 1. Instantiate the Scramble class
        var label = new Label(scrambler.generateScramble());      // 2. Call generateScramble() and pass it to the Label
        label.setStyle("-fx-font-size: 30px;");
        label.setStyle("-fx-font-size: 30px;");
        
        //Stopwatch functionality
        Stopwatch stopwatch = new Stopwatch();

        // Timer label
        var timerLabel = new Label("Stopwatch timer will go here");
        timerLabel.setStyle("-fx-font-size: 60px;");
        Timeline timer = new Timeline
        (
            new KeyFrame(Duration.millis(10), event -> {
                timerLabel.setText(String.format("%.3f", stopwatch.getCurrentTime()));
            })        
        );
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();

        // Statistics VBox
        VBox statsBox = new VBox();

        var bestStat = new Label("Best: --:--");
        bestStat.setStyle("-fx-font-size: 30px;");

        var worstStat = new Label("Worst: --:--");
        worstStat.setStyle("-fx-font-size: 30px;");

        var averageStat = new Label("Average: --:--");
        averageStat.setStyle("-fx-font-size: 30px;");

        var solvesStat = new Label("Solves Completed: 0");
        Button clearButton = new Button("Clear Statistics");
        clearButton.setOnAction(event -> {
            stopwatch.clear();
            bestStat.setText("Best: --:--");
            worstStat.setText("Worst: --:--");
            averageStat.setText("Average: --:--");
            solvesStat.setText("Solves Completed: 0");
            clearButton.getScene().getRoot().requestFocus();
        });
        solvesStat.setStyle("-fx-font-size: 30px;");

        statsBox.setStyle("-fx-border-color: black; -fx-border-width: 2px; -fx-padding: 10px;");
        statsBox.getChildren().addAll(bestStat, worstStat, averageStat, solvesStat, clearButton);
        statsBox.setAlignment(Pos.CENTER_RIGHT);
        statsBox.setPrefWidth(200);
        statsBox.setPrefSize(300, 180);

        // Algorithm buttons
        var OLL = new Button("OLL");
        var PLL = new Button("PLL");

        OLL.setStyle("-fx-font-size: 20px; -fx-padding: 10px 25px;");
        PLL.setStyle("-fx-font-size: 20px; -fx-padding: 10px 25px;");

        // Button HBox
        HBox buttonBox = new HBox(OLL, PLL);
        buttonBox.setSpacing(15);
        buttonBox.setAlignment(Pos.TOP_CENTER);

        // Scrolling algorithm menu
        VBox algorithmList = new VBox();

        ScrollPane algorithmMenu = new ScrollPane(algorithmList);
        algorithmMenu.setFitToWidth(true);

        // Main algorithm VBox
        VBox algorithmBox = new VBox(buttonBox, algorithmMenu);
        algorithmBox.setSpacing(10);
        algorithmBox.setAlignment(Pos.TOP_CENTER);
        algorithmBox.setStyle("-fx-border-color: black; -fx-border-width: 2px; -fx-padding: 10px;");
        algorithmBox.setPrefSize(250, 120);
        algorithmBox.setMinSize(250, 120);
        algorithmBox.setMaxSize(250, 120);

        VBox.setVgrow(algorithmMenu, Priority.ALWAYS);

        // Bottom section
        BorderPane bottomSection = new BorderPane();
        bottomSection.setLeft(algorithmBox);
        algorithmBox.setTranslateX(150);
        algorithmBox.setTranslateY(-15);
        bottomSection.setRight(statsBox);

        // Window layout
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(45));

        // Position labels
        root.setTop(label);
        root.setCenter(timerLabel);
        root.setBottom(bottomSection);

        // Center labels horizontally
        BorderPane.setAlignment(label, Pos.TOP_CENTER);
        BorderPane.setAlignment(timerLabel, Pos.CENTER);
        BorderPane.setAlignment(statsBox, Pos.BOTTOM_RIGHT);

        // Scene and stage
        var scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.SPACE) {
                if (stopwatch.isRunning()) 
                {
                    stopwatch.stop();
                    solvesStat.setText("Solves Completed: " + stopwatch.getSolved());
                    bestStat.setText(String.format("Best: %.3f", stopwatch.getBest()));
                    worstStat.setText(String.format("Worst: %.3f", stopwatch.getWorst()));
                    averageStat.setText(String.format("Average: %.3f", stopwatch.getAverage()));
                    label.setText(scrambler.generateScramble());
                }
                
                else if (!spaceHeld) {
                    spaceHeld = true;
                }
            }
            event.consume();
        });
        
        scene.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
            if (event.getCode() == KeyCode.SPACE && spaceHeld) {
                stopwatch.start();
                spaceHeld = false;
            }
            event.consume();
        });
        root.requestFocus();
    }

    public static void main(String[] args) {
        launch();
    }
}
