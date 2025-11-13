package com.deathchatter;

import com.deathchatter.sensors.SensorManager;
import com.deathchatter.dictionary.WordDictionary;
import com.deathchatter.audio.SimpleSoundManager;

/**
 * Simple console test for DeathChatter core functionality
 * Tests sensor simulation and word dictionary without JavaFX GUI
 */
public class ConsoleTest {
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("DeathChatter Console Test");
        System.out.println("EMF & Temperature Spike Detection Test");
        System.out.println("===========================================");
        System.out.println();
        
        // Test Word Dictionary
        System.out.println("Testing Word Dictionary...");
        WordDictionary dictionary = new WordDictionary();
        System.out.println("Dictionary loaded with " + dictionary.getWordCount() + " words");
        System.out.println("Sample words:");
        for (int i = 0; i < 10; i++) {
            System.out.println("  " + (i + 1) + ". " + dictionary.getRandomWord());
        }
        System.out.println();
        
        // Test Sensor Manager
        System.out.println("Testing Sensor Manager...");
        SensorManager sensorManager = new SensorManager();
        SimpleSoundManager soundManager = new SimpleSoundManager();
        
        // Set up spike detection listener
        sensorManager.setSpikeDetectionListener((sensorType, value) -> {
            String detectedWord = dictionary.getRandomWord();
            System.out.printf("*** SPIKE DETECTED *** %s: %.2f - Word: %s (SPEAKING)%n", 
                             sensorType, value, detectedWord);
            
            // Play bleep and speak the word
            soundManager.playBleepAndSpeak(detectedWord);
        });
        
        // Start monitoring
        System.out.println("Starting sensor monitoring for 30 seconds...");
        System.out.println("Listening for EMF and temperature spikes...");
        System.out.println("(Press Ctrl+C to stop early)");
        System.out.println();
        
        sensorManager.startMonitoring();
        
        // Run for 30 seconds
        try {
            Thread.sleep(30000);
        } catch (InterruptedException e) {
            System.out.println("Test interrupted.");
        }
        
        // Stop monitoring
        sensorManager.stopMonitoring();
        soundManager.cleanup();
        
        System.out.println();
        System.out.println("Test completed!");
        System.out.println("===========================================");
    }
}