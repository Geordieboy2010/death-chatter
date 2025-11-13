package com.deathchatter;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.image.PixelWriter;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import javafx.animation.TranslateTransition;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import com.deathchatter.sensors.SensorManager;
import com.deathchatter.dictionary.WordDictionary;
import com.deathchatter.audio.SoundManager;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * DeathChatter - Cross-platform EMF and Temperature Detection App
 * 
 * This application detects EMF and temperature spikes using device sensors
 * and displays paranormal words/phrases when anomalies are detected.
 */
public class DeathChatterApp extends Application {
    
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    
    private SensorManager sensorManager;
    private WordDictionary wordDictionary;
    private SoundManager soundManager;
    
    // UI Components
    private Label lcdDisplay;
    private Button startButton;
    private Button stopButton;
    private Button logButton;
    private ImageView backgroundImageView;
    private ImageView bellImageView;
    private boolean isRunning = false;
    
    // Bell animation and pressure detection
    private TranslateTransition bellAnimation;
    private Timeline bellSoundTimer;
    private Timeline pressureMonitoringTimer;
    private double lastAtmosphericPressure = 1013.25; // Standard atmospheric pressure in hPa
    private static final double PRESSURE_THRESHOLD = 3.0; // Higher threshold for rare triggering
    
    // Session logging
    private List<String> sessionLog;
    private LocalDateTime sessionStartTime;
    
    @Override
    public void start(Stage primaryStage) {
        try {
            // Initialize managers
            initializeManagers();
            
            // Set application icon
            try {
                Image icon = new Image(getClass().getResourceAsStream("/deathchattericon.png"));
                primaryStage.getIcons().add(icon);
                
                // Also try to load different sizes if available
                try {
                    Image smallIcon = new Image(getClass().getResourceAsStream("/deathchattericon.png"), 16, 16, true, true);
                    Image mediumIcon = new Image(getClass().getResourceAsStream("/deathchattericon.png"), 32, 32, true, true);
                    Image largeIcon = new Image(getClass().getResourceAsStream("/deathchattericon.png"), 48, 48, true, true);
                    primaryStage.getIcons().addAll(smallIcon, mediumIcon, largeIcon);
                } catch (Exception e) {
                    // If multiple sizes fail, that's okay - we have the main icon
                }
                
                System.out.println("Application icon loaded successfully");
            } catch (Exception e) {
                System.err.println("Could not load application icon: " + e.getMessage());
            }
            
            // Setup UI
            setupUserInterface(primaryStage);
            
            primaryStage.setTitle("Death Chatter");
            primaryStage.show();
            
        } catch (Exception e) {
            e.printStackTrace();
            Platform.exit();
        }
    }
    
    private void initializeManagers() {
        sensorManager = new SensorManager();
        wordDictionary = new WordDictionary();
        soundManager = new SoundManager();
        sessionLog = new ArrayList<>();
        
        // Set up sensor event listener
        sensorManager.setSpikeDetectionListener((sensorType, value) -> {
            if (isRunning) {
                Platform.runLater(() -> {
                    handleSpikeDetection(sensorType, value);
                });
            }
        });
    }
    
    private void setupUserInterface(Stage primaryStage) {
        // Load background image and remove grey mark from bottom right
        try {
            System.out.println("Loading background image: /deathchatterback.png");
            
            // Load the original image
            java.io.InputStream imageStream = getClass().getResourceAsStream("/deathchatterback.png");
            if (imageStream == null) {
                throw new RuntimeException("Background image not found in resources");
            }
            
            Image originalImage = new Image(imageStream);
            System.out.println("Original image loaded - Width: " + originalImage.getWidth() + ", Height: " + originalImage.getHeight());
            
            // Create a modified version without the grey mark in bottom right
            Image cleanedImage = removeGreyMarkFromBottomRight(originalImage);
            
            backgroundImageView = new ImageView(cleanedImage);
            backgroundImageView.setFitWidth(WINDOW_WIDTH);
            backgroundImageView.setFitHeight(WINDOW_HEIGHT);
            backgroundImageView.setPreserveRatio(false);
            
            System.out.println("Background image configured with grey mark removed");
        } catch (Exception e) {
            System.err.println("Could not load background image: " + e.getMessage());
            e.printStackTrace();
            backgroundImageView = new ImageView(); // Empty image view
        }
        
        // Create main layout
        StackPane root = new StackPane();
        root.getChildren().add(backgroundImageView);
        
        // Create overlay panel for controls
        VBox overlayPanel = createOverlayPanel();
        root.getChildren().add(overlayPanel);
        
        // Create and add atmospheric pressure bell in bottom left
        createAtmosphericBell();
        StackPane.setAlignment(bellImageView, Pos.BOTTOM_LEFT);
        StackPane.setMargin(bellImageView, new Insets(20, 20, 20, 20));
        root.getChildren().add(bellImageView);
        
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
    }
    
    private VBox createOverlayPanel() {
        VBox overlayPanel = new VBox(20);
        overlayPanel.setAlignment(Pos.CENTER);
        overlayPanel.setPadding(new Insets(50));
        
        // Create LCD Display
        createLCDDisplay();
        
        // Create control buttons
        HBox buttonPanel = createButtonPanel();
        
        // Add components to overlay
        overlayPanel.getChildren().addAll(lcdDisplay, buttonPanel);
        
        return overlayPanel;
    }
    
    private void createLCDDisplay() {
        lcdDisplay = new Label("READY");
        lcdDisplay.getStyleClass().add("lcd-display");
        lcdDisplay.setFont(Font.font("Consolas", FontWeight.BOLD, 24));
        lcdDisplay.setTextFill(Color.LIME);
        lcdDisplay.setStyle(
            "-fx-background-color: black;" +
            "-fx-border-color: #333333;" +
            "-fx-border-width: 3px;" +
            "-fx-border-radius: 5px;" +
            "-fx-background-radius: 5px;" +
            "-fx-padding: 20px;" +
            "-fx-min-width: 400px;" +
            "-fx-min-height: 100px;" +
            "-fx-alignment: center;"
        );
    }
    
    private HBox createButtonPanel() {
        HBox buttonPanel = new HBox(20);
        buttonPanel.setAlignment(Pos.CENTER);
        
        // Start button (Ghost-like Green)
        startButton = new Button("👻 START");
        startButton.getStyleClass().add("ghost-start-button");
        startButton.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        startButton.setStyle(
            "-fx-background-color: linear-gradient(to bottom, rgba(0, 255, 0, 0.25), rgba(0, 200, 0, 0.15));" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 18px;" +
            "-fx-min-width: 140px;" +
            "-fx-min-height: 60px;" +
            "-fx-border-color: #00FF00;" +
            "-fx-border-width: 3px;" +
            "-fx-border-radius: 20px;" +
            "-fx-background-radius: 20px;" +
            "-fx-opacity: 0.7;" +
            "-fx-effect: dropshadow(gaussian, rgba(0, 255, 0, 0.6), 15, 0.7, 0, 0);"
        );
        
        // Stop button (Ghost-like Red)
        stopButton = new Button("👻 STOP");
        stopButton.getStyleClass().add("ghost-stop-button");
        stopButton.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        stopButton.setStyle(
            "-fx-background-color: linear-gradient(to bottom, rgba(255, 0, 0, 0.25), rgba(200, 0, 0, 0.15));" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 18px;" +
            "-fx-min-width: 140px;" +
            "-fx-min-height: 60px;" +
            "-fx-border-color: #FF0000;" +
            "-fx-border-width: 3px;" +
            "-fx-border-radius: 20px;" +
            "-fx-background-radius: 20px;" +
            "-fx-opacity: 0.7;" +
            "-fx-effect: dropshadow(gaussian, rgba(255, 0, 0, 0.6), 15, 0.7, 0, 0);"
        );
        
        // Ghost hover effects
        startButton.setOnMouseEntered(e -> {
            startButton.setStyle(startButton.getStyle() + 
                "-fx-opacity: 1.0;" +
                "-fx-effect: dropshadow(gaussian, rgba(0, 255, 0, 0.9), 25, 0.8, 0, 0);" +
                "-fx-scale-x: 1.05;" +
                "-fx-scale-y: 1.05;"
            );
        });
        startButton.setOnMouseExited(e -> {
            startButton.setStyle(
                "-fx-background-color: linear-gradient(to bottom, rgba(0, 255, 0, 0.3), rgba(0, 200, 0, 0.1));" +
                "-fx-text-fill: #00FF00;" +
                "-fx-min-width: 140px;" +
                "-fx-min-height: 60px;" +
                "-fx-border-color: #00AA00;" +
                "-fx-border-width: 2px;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-opacity: 0.8;" +
                "-fx-effect: dropshadow(gaussian, rgba(0, 255, 0, 0.6), 15, 0.7, 0, 0);" +
                "-fx-scale-x: 1.0;" +
                "-fx-scale-y: 1.0;"
            );
        });
        
        stopButton.setOnMouseEntered(e -> {
            stopButton.setStyle(stopButton.getStyle() + 
                "-fx-opacity: 1.0;" +
                "-fx-effect: dropshadow(gaussian, rgba(255, 0, 0, 0.9), 25, 0.8, 0, 0);" +
                "-fx-scale-x: 1.05;" +
                "-fx-scale-y: 1.05;"
            );
        });
        stopButton.setOnMouseExited(e -> {
            stopButton.setStyle(
                "-fx-background-color: linear-gradient(to bottom, rgba(255, 0, 0, 0.3), rgba(200, 0, 0, 0.1));" +
                "-fx-text-fill: #FF0000;" +
                "-fx-min-width: 140px;" +
                "-fx-min-height: 60px;" +
                "-fx-border-color: #CC0000;" +
                "-fx-border-width: 2px;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-opacity: 0.8;" +
                "-fx-effect: dropshadow(gaussian, rgba(255, 0, 0, 0.6), 15, 0.7, 0, 0);" +
                "-fx-scale-x: 1.0;" +
                "-fx-scale-y: 1.0;"
            );
        });
        
        // Add hover effects for ghost buttons
        startButton.setOnMouseEntered(e -> {
            startButton.setStyle(
                "-fx-background-color: linear-gradient(to bottom, rgba(0, 255, 0, 0.4), rgba(0, 200, 0, 0.25));" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 18px;" +
                "-fx-min-width: 140px;" +
                "-fx-min-height: 60px;" +
                "-fx-border-color: #00FF00;" +
                "-fx-border-width: 3px;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-opacity: 0.85;" +
                "-fx-effect: dropshadow(gaussian, rgba(0, 255, 0, 0.8), 20, 0.9, 0, 0);"
            );
        });
        
        startButton.setOnMouseExited(e -> {
            startButton.setStyle(
                "-fx-background-color: linear-gradient(to bottom, rgba(0, 255, 0, 0.25), rgba(0, 200, 0, 0.15));" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 18px;" +
                "-fx-min-width: 140px;" +
                "-fx-min-height: 60px;" +
                "-fx-border-color: #00FF00;" +
                "-fx-border-width: 3px;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-opacity: 0.7;" +
                "-fx-effect: dropshadow(gaussian, rgba(0, 255, 0, 0.6), 15, 0.7, 0, 0);"
            );
        });
        
        stopButton.setOnMouseEntered(e -> {
            stopButton.setStyle(
                "-fx-background-color: linear-gradient(to bottom, rgba(255, 0, 0, 0.4), rgba(200, 0, 0, 0.25));" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 18px;" +
                "-fx-min-width: 140px;" +
                "-fx-min-height: 60px;" +
                "-fx-border-color: #FF0000;" +
                "-fx-border-width: 3px;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-opacity: 0.85;" +
                "-fx-effect: dropshadow(gaussian, rgba(255, 0, 0, 0.8), 20, 0.9, 0, 0);"
            );
        });
        
        stopButton.setOnMouseExited(e -> {
            stopButton.setStyle(
                "-fx-background-color: linear-gradient(to bottom, rgba(255, 0, 0, 0.25), rgba(200, 0, 0, 0.15));" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 18px;" +
                "-fx-min-width: 140px;" +
                "-fx-min-height: 60px;" +
                "-fx-border-color: #FF0000;" +
                "-fx-border-width: 3px;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-opacity: 0.7;" +
                "-fx-effect: dropshadow(gaussian, rgba(255, 0, 0, 0.6), 15, 0.7, 0, 0);"
            );
        });
        
        // Log button (Ghost-like Blue)
        logButton = new Button("📝 LOG");
        logButton.getStyleClass().add("ghost-log-button");
        logButton.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        logButton.setStyle(
            "-fx-background-color: linear-gradient(to bottom, rgba(0, 100, 255, 0.25), rgba(0, 80, 200, 0.15));" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 18px;" +
            "-fx-min-width: 140px;" +
            "-fx-min-height: 60px;" +
            "-fx-border-color: #0080FF;" +
            "-fx-border-width: 3px;" +
            "-fx-border-radius: 20px;" +
            "-fx-background-radius: 20px;" +
            "-fx-opacity: 0.7;" +
            "-fx-effect: dropshadow(gaussian, rgba(0, 100, 255, 0.6), 15, 0.7, 0, 0);"
        );
        
        // Log button hover effects
        logButton.setOnMouseEntered(e -> {
            logButton.setStyle(
                "-fx-background-color: linear-gradient(to bottom, rgba(0, 100, 255, 0.4), rgba(0, 80, 200, 0.25));" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 18px;" +
                "-fx-min-width: 140px;" +
                "-fx-min-height: 60px;" +
                "-fx-border-color: #0080FF;" +
                "-fx-border-width: 3px;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-opacity: 0.85;" +
                "-fx-effect: dropshadow(gaussian, rgba(0, 100, 255, 0.8), 20, 0.9, 0, 0);"
            );
        });
        
        logButton.setOnMouseExited(e -> {
            logButton.setStyle(
                "-fx-background-color: linear-gradient(to bottom, rgba(0, 100, 255, 0.25), rgba(0, 80, 200, 0.15));" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 18px;" +
                "-fx-min-width: 140px;" +
                "-fx-min-height: 60px;" +
                "-fx-border-color: #0080FF;" +
                "-fx-border-width: 3px;" +
                "-fx-border-radius: 20px;" +
                "-fx-background-radius: 20px;" +
                "-fx-opacity: 0.7;" +
                "-fx-effect: dropshadow(gaussian, rgba(0, 100, 255, 0.6), 15, 0.7, 0, 0);"
            );
        });
        
        // Button actions
        startButton.setOnAction(e -> startDetection());
        stopButton.setOnAction(e -> stopDetection());
        logButton.setOnAction(e -> saveSessionLog());
        
        // Initially disable stop button
        stopButton.setDisable(true);
        
        // Add floating animation to buttons for ghost effect
        addFloatingAnimation(startButton);
        addFloatingAnimation(stopButton);
        addFloatingAnimation(logButton);
        
        buttonPanel.getChildren().addAll(startButton, stopButton, logButton);
        return buttonPanel;
    }
    
    /**
     * Add floating ghost-like animation to buttons
     */
    private void addFloatingAnimation(Button button) {
        // Create a subtle floating effect
        TranslateTransition floatUp = new TranslateTransition(Duration.seconds(2), button);
        floatUp.setFromY(0);
        floatUp.setToY(-8); // Float up 8 pixels
        floatUp.setAutoReverse(true);
        floatUp.setCycleCount(Timeline.INDEFINITE);
        
        // Add slight opacity pulsing for ethereal effect
        Timeline opacityPulse = new Timeline(
            new KeyFrame(Duration.ZERO, e -> button.setOpacity(0.8)),
            new KeyFrame(Duration.seconds(1), e -> button.setOpacity(0.95)),
            new KeyFrame(Duration.seconds(2), e -> button.setOpacity(0.8))
        );
        opacityPulse.setCycleCount(Timeline.INDEFINITE);
        
        // Start animations
        floatUp.play();
        opacityPulse.play();
        
        // Store animations so they can be stopped if needed
        button.getProperties().put("floatAnimation", floatUp);
        button.getProperties().put("pulseAnimation", opacityPulse);
    }
    
    private void startDetection() {
        isRunning = true;
        startButton.setDisable(true);
        stopButton.setDisable(false);
        
        // Initialize new session
        initializeSession();
        
        lcdDisplay.setText("SCANNING...");
        lcdDisplay.setTextFill(Color.YELLOW);
        
        // Start sensor monitoring
        sensorManager.startMonitoring();
        
        // Start atmospheric pressure monitoring (every 2 seconds)
        startPressureMonitoring();
        
        System.out.println("DeathChatter detection started");
    }
    
    private void stopDetection() {
        isRunning = false;
        startButton.setDisable(false);
        stopButton.setDisable(true);
        
        lcdDisplay.setText("READY");
        lcdDisplay.setTextFill(Color.LIME);
        
        // Stop sensor monitoring
        sensorManager.stopMonitoring();
        
        // Stop atmospheric pressure monitoring
        stopPressureMonitoring();
        
        System.out.println("DeathChatter detection stopped");
    }
    
    private void handleSpikeDetection(String sensorType, double value) {
        // Get random word from dictionary
        String detectedWord = wordDictionary.getRandomWord();
        
        // Log the detected word with timestamp
        logDetectedWord(detectedWord, sensorType, value);
        
        // Play bleep sound AND speak the word
        soundManager.playBleepAndSpeak(detectedWord);
        
        // Display word on LCD
        lcdDisplay.setText(detectedWord.toUpperCase());
        lcdDisplay.setTextFill(Color.RED);
        
        System.out.printf("SPIKE DETECTED - %s: %.2f - Word: %s (SPEAKING)%n", 
                         sensorType, value, detectedWord);
        
        // Reset display after 5 seconds (longer to accommodate speech)
        Thread resetThread = new Thread(() -> {
            try {
                Thread.sleep(5000); // Extended time for speech
                Platform.runLater(() -> {
                    if (isRunning) {
                        lcdDisplay.setText("SCANNING...");
                        lcdDisplay.setTextFill(Color.YELLOW);
                    }
                });
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        resetThread.setDaemon(true);
        resetThread.start();
    }
    
    /**
     * Remove grey and white marks from the bottom right corner of the background image
     */
    private Image removeGreyMarkFromBottomRight(Image originalImage) {
        try {
            int width = (int) originalImage.getWidth();
            int height = (int) originalImage.getHeight();
            
            // Create a writable copy of the image
            WritableImage writableImage = new WritableImage(width, height);
            PixelReader pixelReader = originalImage.getPixelReader();
            PixelWriter pixelWriter = writableImage.getPixelWriter();
            
            // Define the area in bottom right to clean (adjust these values as needed)
            int cleanAreaWidth = 150;  // Width of area to clean from right edge
            int cleanAreaHeight = 100; // Height of area to clean from bottom edge
            
            // Copy the image pixel by pixel, modifying the bottom right area
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    // Check if we're in the bottom right area that needs cleaning
                    boolean inBottomRight = (x >= width - cleanAreaWidth) && (y >= height - cleanAreaHeight);
                    
                    if (inBottomRight) {
                        // Get the pixel color
                        javafx.scene.paint.Color pixelColor = pixelReader.getColor(x, y);
                        
                        double red = pixelColor.getRed();
                        double green = pixelColor.getGreen();
                        double blue = pixelColor.getBlue();
                        
                        // Detect grey colors (where R, G, B values are similar and in grey range)
                        boolean isGrey = Math.abs(red - green) < 0.1 && 
                                        Math.abs(green - blue) < 0.1 && 
                                        Math.abs(red - blue) < 0.1 &&
                                        red > 0.3 && red < 0.8; // Grey range
                        
                        // Detect white colors (high brightness)
                        boolean isWhite = red > 0.85 && green > 0.85 && blue > 0.85;
                        
                        // Detect light colors that should be darkened
                        boolean isLightColor = (red + green + blue) / 3.0 > 0.7;
                        
                        if (isGrey || isWhite || isLightColor) {
                            // Replace unwanted colors with black to blend with background
                            pixelWriter.setColor(x, y, javafx.scene.paint.Color.BLACK);
                        } else {
                            // Keep original pixel
                            pixelWriter.setColor(x, y, pixelColor);
                        }
                    } else {
                        // Outside the cleaning area, keep original pixel
                        pixelWriter.setColor(x, y, pixelReader.getColor(x, y));
                    }
                }
            }
            
            System.out.println("Removed grey/white marks from bottom right area (" + cleanAreaWidth + "x" + cleanAreaHeight + " pixels)");
            return writableImage;
            
        } catch (Exception e) {
            System.err.println("Error removing marks: " + e.getMessage());
            return originalImage; // Return original if processing fails
        }
    }
    
    @Override
    public void stop() throws Exception {
        if (sensorManager != null) {
            sensorManager.stopMonitoring();
        }
        if (soundManager != null) {
            soundManager.cleanup();
        }
        super.stop();
    }
    
    /**
     * Log a detected word with timestamp and sensor information
     */
    private void logDetectedWord(String word, String sensorType, double value) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = now.format(formatter);
        
        String logEntry = String.format("[%s] %s detected (%.2f) - Word: %s", 
                                      timestamp, sensorType, value, word);
        sessionLog.add(logEntry);
        
        System.out.println("Logged: " + logEntry);
    }
    
    /**
     * Save the current session log to a file
     */
    private void saveSessionLog() {
        if (sessionLog.isEmpty()) {
            System.out.println("No words detected in this session to log.");
            lcdDisplay.setText("NO WORDS TO LOG");
            lcdDisplay.setTextFill(Color.ORANGE);
            return;
        }
        
        try {
            // Create logs directory if it doesn't exist
            File logsDir = new File("logs");
            if (!logsDir.exists()) {
                logsDir.mkdirs();
            }
            
            // Generate filename with timestamp
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter fileFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
            String filename = String.format("logs/deathchatter_session_%s.txt", now.format(fileFormatter));
            
            // Write log file
            try (FileWriter writer = new FileWriter(filename)) {
                writer.write("DeathChatter Session Log\n");
                writer.write("========================\n");
                writer.write(String.format("Session Date: %s\n", now.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))));
                writer.write(String.format("Total Words Detected: %d\n", sessionLog.size()));
                writer.write(String.format("Dictionary Size: %d words\n\n", wordDictionary.getWordCount()));
                
                writer.write("Detection Log:\n");
                writer.write("--------------\n");
                for (String logEntry : sessionLog) {
                    writer.write(logEntry + "\n");
                }
                
                writer.write("\n--- End of Session ---\n");
            }
            
            System.out.printf("Session log saved to: %s (%d entries)%n", filename, sessionLog.size());
            lcdDisplay.setText("LOG SAVED");
            lcdDisplay.setTextFill(Color.GREEN);
            
            // Clear the session log for the next session
            sessionLog.clear();
            
        } catch (IOException e) {
            System.err.println("Error saving session log: " + e.getMessage());
            lcdDisplay.setText("LOG SAVE FAILED");
            lcdDisplay.setTextFill(Color.RED);
        }
    }
    
    /**
     * Initialize a new session
     */
    private void initializeSession() {
        sessionStartTime = LocalDateTime.now();
        sessionLog.clear();
        System.out.println("New session initialized at: " + sessionStartTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
    }
    
    /**
     * Create atmospheric pressure bell component
     */
    private void createAtmosphericBell() {
        try {
            // Load bell image
            Image bellImage = new Image(getClass().getResourceAsStream("/bell.png"));
            if (bellImage.isError()) {
                throw new RuntimeException("Bell image failed to load");
            }
            bellImageView = new ImageView(bellImage);
            bellImageView.setFitWidth(48);
            bellImageView.setFitHeight(48);
            bellImageView.setOpacity(0.7);
            
            // Create bell animation (swinging motion)
            bellAnimation = new TranslateTransition(Duration.millis(300), bellImageView);
            bellAnimation.setFromX(0);
            bellAnimation.setToX(10);
            bellAnimation.setCycleCount(6);
            bellAnimation.setAutoReverse(true);
            
            System.out.println("Atmospheric pressure bell initialized");
        } catch (Exception e) {
            System.err.println("Could not load bell image: " + e.getMessage());
            // Create a simple text-based bell as fallback
            Label fallbackBell = new Label("🔔");
            fallbackBell.setStyle("-fx-font-size: 32px; -fx-text-fill: #FFD700;");
            
            // Convert the Label to an ImageView for consistency
            bellImageView = new ImageView();
            // We'll use the fallback by creating a simple colored rectangle
            bellImageView.setFitWidth(48);
            bellImageView.setFitHeight(48);
            bellImageView.setOpacity(0.7);
            
            // Create animation for the fallback
            bellAnimation = new TranslateTransition(Duration.millis(300), bellImageView);
            bellAnimation.setFromX(0);
            bellAnimation.setToX(10);
            bellAnimation.setCycleCount(6);
            bellAnimation.setAutoReverse(true);
            
            System.out.println("Using fallback bell representation");
        }
    }
    
    /**
     * Check atmospheric pressure and trigger bell if significant change detected
     */
    private void checkAtmosphericPressure() {
        // Simulate atmospheric pressure reading (in a real app, this would come from a sensor)
        double currentPressure = generateSimulatedPressure();
        
        // Check if pressure change exceeds threshold
        double pressureChange = Math.abs(currentPressure - lastAtmosphericPressure);
        
        if (pressureChange >= PRESSURE_THRESHOLD) {
            System.out.println("SIGNIFICANT PRESSURE CHANGE DETECTED! Triggering bell...");
            triggerAtmosphericBell(currentPressure, pressureChange);
            lastAtmosphericPressure = currentPressure;
        }
    }
    
    /**
     * Generate simulated atmospheric pressure with occasional spikes
     */
    private double generateSimulatedPressure() {
        // Base pressure around standard atmospheric pressure (1013.25 hPa)
        double basePressure = 1013.25;
        
        // Add small random variations
        double variation = (Math.random() - 0.5) * 2.0; // ±1 hPa normal variation
        
        // Rarely add larger spikes (simulating significant weather changes or paranormal activity)
        if (Math.random() < 0.05) { // Only 5% chance of significant change
            double spike = (Math.random() - 0.5) * 8.0; // ±4 hPa spike
            variation += spike;
        }
        
        return basePressure + variation;
    }
    
    /**
     * Start atmospheric pressure monitoring
     */
    private void startPressureMonitoring() {
        if (pressureMonitoringTimer != null) {
            pressureMonitoringTimer.stop();
        }
        
        pressureMonitoringTimer = new Timeline(new KeyFrame(Duration.seconds(10), e -> {
            if (isRunning) {
                checkAtmosphericPressure();
            }
        }));
        pressureMonitoringTimer.setCycleCount(Timeline.INDEFINITE);
        pressureMonitoringTimer.play();
        
        System.out.println("Atmospheric pressure monitoring started (every 10 seconds)");
    }
    
    /**
     * Stop atmospheric pressure monitoring
     */
    private void stopPressureMonitoring() {
        if (pressureMonitoringTimer != null) {
            pressureMonitoringTimer.stop();
            System.out.println("Atmospheric pressure monitoring stopped");
        }
    }
    
    /**
     * Trigger atmospheric bell animation and sound
     */
    private void triggerAtmosphericBell(double currentPressure, double pressureChange) {
        Platform.runLater(() -> {
            if (bellImageView != null && bellAnimation != null) {
                // Make bell visible and start animation
                bellImageView.setOpacity(1.0);
                bellAnimation.play();
                
                // Play bell sound
                if (soundManager != null) {
                    soundManager.playBellSound();
                }
                
                // Log the atmospheric event
                String logEntry = String.format("Atmospheric pressure change detected: %.2f hPa (change: %.2f hPa)", 
                                               currentPressure, pressureChange);
                logDetectedWord("ATMOSPHERIC PRESSURE CHANGE", "Barometric", currentPressure);
                
                // Gradually fade bell back to normal opacity
                Timeline fadeOut = new Timeline(
                    new KeyFrame(Duration.seconds(3), e -> {
                        bellImageView.setOpacity(0.7);
                    })
                );
                fadeOut.play();
                
                System.out.println(logEntry);
            }
        });
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}