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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

/**
 * Main JavaFX application window for the Rubik's Cube Scrambler.
 * Displays the scramble, stopwatch, solve statistics, and OLL/PLL algorithm menus.
 */
public class Window extends Application {
    
    // Tracks whether the space bar is currently being held down.
    private boolean spaceHeld = false;

    // Object used to access the OLL case names, algorithms, and categories.
    private OLLCases ollCases = new OLLCases();
    

    // Creates and displays the main application window.
    @Override
    public void start(Stage stage) {

        // Creates the scramble generator and displays an initial scramble.
        Scramble scrambler = new Scramble();                      
        var label = new Label(scrambler.generateScramble());      
        label.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        
        // Creates the stopwatch object used to track solve times and statistics.
        Stopwatch stopwatch = new Stopwatch();

        // Creates and styles the label that displays the current stopwatch time.
        var timerLabel = new Label("Stopwatch timer will go here");
        timerLabel.setStyle("-fx-font-size: 60px; -fx-text-fill: white;");

        // Timeline repeatedly updates the stopwatch display every 10 milliseconds.
        Timeline timer = new Timeline
        (
            new KeyFrame(Duration.millis(10), event -> {
                timerLabel.setText(String.format("%.3f", stopwatch.getCurrentTime()));
            })        
        );

        // Repeats the timer update indefinitely and starts the timeline.
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();

        // VBox that holds the solve statistics and clear statistics button.
        VBox statsBox = new VBox();

        // Label displaying the fastest completed solve.
        var bestStat = new Label("Best: --:--");
        bestStat.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");

        // Label displaying the slowest completed solve.
        var worstStat = new Label("Worst: --:--");
        worstStat.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");

        // Label displaying the average of the five most recent solves.
        var averageStat = new Label("Average: --:--");
        averageStat.setStyle("-fx-font-size: 30px; -fx-text-fill: white;");
        
        // Label displaying the total number of completed solves.
        var solvesStat = new Label("Solves Completed: 0");
        solvesStat.setStyle("-fx-font-size: 20px; -fx-text-fill: white;");
        
        // Button that clears all recorded solve statistics.
        Button clearButton = new Button("Clear Statistics");
        clearButton.setStyle(
                "-fx-background-color: #333333;"
                + "-fx-text-fill: white;"
                + "-fx-border-color: white;"
                + "-fx-border-width: 2px;"
        );

        // Clears the stopwatch data and resets every statistics label.
        clearButton.setOnAction(event -> {
            stopwatch.clear();
            
            bestStat.setText("Best: --:--");
            worstStat.setText("Worst: --:--");
            averageStat.setText("Average: --:--");
            solvesStat.setText("Solves Completed: 0");
            
            // Returns keyboard focus to the main window after clearing statistics.
            clearButton.getScene().getRoot().requestFocus();
        });

        // Styles the statistics section with a dark background and white border.
        statsBox.setStyle(
                "-fx-background-color: #1E1E1E;"
                + "-fx-border-color: white;"
                + "-fx-border-width: 3px;"
                + "-fx-padding: 10px;"
        );

        // Adds all statistics labels and the clear button to the VBox.
        statsBox.getChildren().addAll(bestStat, worstStat, averageStat, solvesStat, clearButton);
        statsBox.setAlignment(Pos.CENTER_RIGHT);

        // Buttons used to switch between OLL and PLL algorithm menus.
        var OLL = new Button("OLL");
        var PLL = new Button("PLL");

        // Styles the OLL button.
        OLL.setStyle(
                "-fx-font-size: 20px;"
                + "-fx-padding: 10px 25px;"
                + "-fx-background-color: #333333;"
                + "-fx-text-fill: white;"
                + "-fx-border-color: white;"
                + "-fx-border-width: 2px;"
        );

        // Styles the PLL button.
        PLL.setStyle(
                "-fx-font-size: 20px;"
                + "-fx-padding: 10px 25px;"
                + "-fx-background-color: #333333;"
                + "-fx-text-fill: white;"
                + "-fx-border-color: white;"
                + "-fx-border-width: 2px;"
        );

        // HBox that places the OLL and PLL buttons next to each other.
        HBox buttonBox = new HBox(OLL, PLL);
        buttonBox.setSpacing(15);
        buttonBox.setAlignment(Pos.TOP_CENTER);

        // VBox that holds the dynamically generated list of algorithm buttons.
        VBox algorithmList = new VBox();
        algorithmList.setStyle("-fx-background-color: #1E1E1E;");

        // ScrollPane allows the algorithm list to be scrolled when it exceeds the available space.
        ScrollPane algorithmMenu = new ScrollPane(algorithmList);
        algorithmMenu.setStyle(
                "-fx-background: #1E1E1E;"
                + "-fx-background-color: #1E1E1E;"
                + "-fx-border-color: white;"
                + "-fx-border-width: 3px;"
        );
        algorithmMenu.setFitToWidth(true);
        
        // Labels used to display information about the currently selected algorithm.
        Label selectedCategory = new Label("Category:");
        Label selectedCase = new Label("OLL Case:");
        Label selectedAlgorithm = new Label("Algorithm:");
        
        // Array that stores the images for all 57 OLL cases.
        Image[] ollImages = new Image[57];

        // Loads each OLL image from the project's resources folder.
        for (int i = 1; i <= 57; i++) {
            ollImages[i - 1] = new Image(
                    getClass().getResourceAsStream("/images/oll/OLL_" + i + ".png")
            );
        }
        
        // Array that stores the images for all 21 PLL cases.
        Image[] pllImages = new Image[21];

        // Object used to access PLL case names, algorithms, and categories.
        PLLCases pllCases = new PLLCases();
        
        // Retrieves all PLL case names to determine which images need to be loaded.
        String[] pllNames = pllCases.getCaseNames();

        // Loads each PLL image using its corresponding case name.
        for (int i = 0; i < pllNames.length; i++) {
            // Replaces spaces with underscores to match the image file names.
            String imageName = pllNames[i].replace(" ", "_");

            pllImages[i] = new Image(
                    getClass().getResourceAsStream("/images/pll/" + imageName + ".png")
            );
        }
        
        // ImageView used to display the selected OLL case image.
        ImageView ollImageView = new ImageView();

        ollImageView.setFitWidth(150);
        ollImageView.setPreserveRatio(true);
        
        // ImageView used to display the selected PLL case image.
        ImageView pllImageView = new ImageView();

        pllImageView.setFitWidth(150);
        pllImageView.setPreserveRatio(true);
        
        // Allows long algorithms to wrap onto multiple lines.
        selectedAlgorithm.setWrapText(true);

        // Styles the labels that display the selected case information.
        selectedCategory.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");
        selectedCase.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");
        selectedAlgorithm.setStyle("-fx-text-fill: white; -fx-font-size: 18px;");

        // VBox that displays the selected category, case, image, and algorithm.
        VBox algorithmDisplay = new VBox(
                20, selectedCategory, selectedCase, ollImageView, pllImageView, selectedAlgorithm
        );
        
        // Styles the selected algorithm display section.
        algorithmDisplay.setStyle(
                "-fx-background-color: #1E1E1E;"
                + "-fx-border-color: white;"
                + "-fx-border-width: 3px;"
                + "-fx-padding: 15px;"
        );
        
        // Event handler that builds and displays the OLL algorithm menu when clicked.
        OLL.setOnAction(event -> {

            // Removes the previously displayed algorithm buttons.
            algorithmList.getChildren().clear();
            
            // Displays the OLL image view and hides the PLL image view.
            ollImageView.setVisible(true);
            ollImageView.setManaged(true);
            pllImageView.setVisible(false);
            pllImageView.setManaged(false);
            
            // Retrieves the OLL categories, case names, algorithms, and category assignments.
            String[] categories = ollCases.getCategories();

            String[] caseNames = ollCases.getCaseNames();
            String[] algorithms = ollCases.getAlgorithms();
            String[] patternCategories = ollCases.getPatternCategories();
            
            // Loops through each OLL category to organize the algorithm menu.
            for (String category : categories) {
                Label categoryLabel = new Label(category);
                categoryLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
                algorithmList.getChildren().add(new Label(" "));
                algorithmList.getChildren().add(categoryLabel);
                
                // Checks every OLL case to find the cases belonging to the current category.
                for (int i = 0; i < caseNames.length; i++) {
                    if (patternCategories[i].equals(category)) {

                        // Stores the current array index for use in the button's event handler.
                        int caseIndex = i;

                        // Extracts the OLL case number from its case name.
                        int ollNumber = Integer.parseInt(caseNames[i].substring(4));

                        // Creates a button displaying the current OLL case name.
                        Button caseButton = new Button(caseNames[i]);
                        caseButton.setStyle("-fx-font-size: 14px; -fx-padding: 8px 15px;");

                        // Updates the selected case information and image when the button is clicked.
                        caseButton.setOnAction(e -> {
                            selectedCategory.setText("Category: " + category);
                            selectedCase.setText("OLL Case: " + caseNames[caseIndex]);
                            selectedAlgorithm.setText("Algorithm: " + algorithms[caseIndex]);
                            ollImageView.setImage(ollImages[ollNumber - 1]);
                        });

                        // Adds the case button to the scrolling algorithm menu.
                        algorithmList.getChildren().add(caseButton);
                    }
                }
            }
        });
        
        // Event handler that builds and displays the PLL algorithm menu when clicked.
        PLL.setOnAction(event -> {

            // Removes the previously displayed algorithm buttons.
            algorithmList.getChildren().clear();

            // Displays the PLL image view and hides the OLL image view.
            ollImageView.setVisible(false);
            ollImageView.setManaged(false);
            pllImageView.setVisible(true);
            pllImageView.setManaged(true);

            // Retrieves the PLL categories, case names, algorithms, and category assignments.
            String[] categories = pllCases.getCategories();
            String[] caseNames = pllCases.getCaseNames();
            String[] algorithms = pllCases.getAlgorithms();
            String[] patternCategories = pllCases.getPatternCategories();

            // Loops through each PLL category to organize the algorithm menu.
            for (String category : categories) {
                Label categoryLabel = new Label(category);
                categoryLabel.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");
                algorithmList.getChildren().add(new Label(" "));
                algorithmList.getChildren().add(categoryLabel);

                // Checks every PLL case to find the cases belonging to the current category.
                for (int i = 0; i < caseNames.length; i++) {
                    if (patternCategories[i].equals(category)) {

                        // Stores the current array index for use in the button's event handler.
                        int caseIndex = i;

                        // Creates a button displaying the current PLL case name.
                        Button caseButton = new Button(caseNames[i]);
                        caseButton.setStyle("-fx-font-size: 14px; -fx-padding: 8px 15px;");

                        // Updates the selected case information and image when the button is clicked.
                        caseButton.setOnAction(e -> {
                            selectedCategory.setText("Category: " + category);
                            selectedCase.setText("PLL Case: " + caseNames[caseIndex]);
                            selectedAlgorithm.setText("Algorithm: " + algorithms[caseIndex]);
                            pllImageView.setImage(pllImages[caseIndex]);
                        });

                        // Adds the case button to the scrolling algorithm menu.
                        algorithmList.getChildren().add(caseButton);
                    }
                }
            }
        });

        // HBox that places the scrolling algorithm menu beside the selected algorithm display.
        HBox algorithmContent = new HBox(10, algorithmMenu, algorithmDisplay);

        // Allows both sections to expand and share the available horizontal space.
        HBox.setHgrow(algorithmMenu, Priority.ALWAYS);
        HBox.setHgrow(algorithmDisplay, Priority.ALWAYS);
        algorithmMenu.setPrefWidth(400);
        algorithmDisplay.setPrefWidth(400);

        // VBox containing the OLL/PLL buttons and the algorithm content.
        VBox algorithmBox = new VBox(buttonBox, algorithmContent);
        VBox.setVgrow(algorithmContent, Priority.ALWAYS);        
        algorithmBox.setSpacing(10);
        algorithmBox.setAlignment(Pos.TOP_CENTER);

        // Styles the entire algorithm section.
        algorithmBox.setStyle(
                "-fx-background-color: #1E1E1E;"
                + "-fx-border-color: white;"
                + "-fx-border-width: 3px;"
                + "-fx-padding: 10px;"
        );

        // Allows the algorithm menu to expand vertically within its container.
        VBox.setVgrow(algorithmMenu, Priority.ALWAYS);

        // GridPane that places the algorithm section and statistics section side by side.
        GridPane bottomSection = new GridPane();

        // Allocates approximately two-thirds of the width to the algorithm section.
        ColumnConstraints algorithmColumn = new ColumnConstraints();
        algorithmColumn.setPercentWidth(66.67);

        // Allocates approximately one-third of the width to the statistics section.
        ColumnConstraints statsColumn = new ColumnConstraints();
        statsColumn.setPercentWidth(33.33);
        
        // Adds the column constraints and places each section in its grid position.
        bottomSection.getColumnConstraints().addAll(algorithmColumn, statsColumn);
        bottomSection.add(algorithmBox, 0, 0);
        bottomSection.add(statsBox, 1, 0);

        // Allows both sections to grow and fill the available grid space.
        GridPane.setHgrow(algorithmBox, Priority.ALWAYS);
        GridPane.setHgrow(statsBox, Priority.ALWAYS);
        GridPane.setVgrow(algorithmBox, Priority.ALWAYS);
        GridPane.setVgrow(statsBox, Priority.ALWAYS);
        
        // Main BorderPane that organizes the overall application window.
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(45));
        root.setStyle("-fx-background-color: black;");

        // Places the scramble at the top, stopwatch in the center, and lower sections at the bottom.
        root.setTop(label);
        root.setCenter(timerLabel);
        root.setBottom(bottomSection);
        BorderPane.setMargin(bottomSection, new Insets(10, 0, 0, 0));
        bottomSection.setMaxHeight(Double.MAX_VALUE);
        bottomSection.setPrefHeight(230);

        // Aligns the scramble, stopwatch, and statistics section within the main layout.
        BorderPane.setAlignment(label, Pos.TOP_CENTER);
        BorderPane.setAlignment(timerLabel, Pos.CENTER);
        BorderPane.setAlignment(statsBox, Pos.BOTTOM_RIGHT);

        // Creates the scene, assigns it to the stage, and displays the application window.
        var scene = new Scene(root, 640, 480);
        stage.setScene(scene);
        stage.show();

        // Handles space bar presses to stop the timer or prepare to start a new solve.
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.SPACE) {

                // If the stopwatch is running, stops it and updates the displayed statistics.
                if (stopwatch.isRunning()) 
                {
                    stopwatch.stop();
                    solvesStat.setText("Solves Completed: " + stopwatch.getSolved());
                    bestStat.setText(String.format("Best: %.3f", stopwatch.getBest()));
                    worstStat.setText(String.format("Worst: %.3f", stopwatch.getWorst()));
                    averageStat.setText(String.format("Average: %.3f", stopwatch.getAverage()));

                    // Generates and displays a new scramble after the solve is completed.
                    label.setText(scrambler.generateScramble());
                }
                
                // If the stopwatch is stopped, records that the space bar has been pressed.
                else if (!spaceHeld) {
                    spaceHeld = true;
                }
            }

            // Prevents the space bar event from triggering other default actions.
            event.consume();
        });
        
        // Handles the release of the space bar to start the stopwatch.
        scene.addEventFilter(KeyEvent.KEY_RELEASED, event -> {
            if (event.getCode() == KeyCode.SPACE && spaceHeld) {
                stopwatch.start();
                spaceHeld = false;
            }

            // Prevents the space bar event from triggering other default actions.
            event.consume();
        });

        // Gives the main window keyboard focus so it can receive space bar events.
        root.requestFocus();
    }

    // Main entry point that launches the JavaFX application.
    public static void main(String[] args) {
        launch();
    }
}
