package com.deathchatter.audio;

import javafx.scene.media.AudioClip;
import javax.sound.sampled.*;
import java.net.URL;
import java.io.ByteArrayInputStream;

/**
 * Manages audio playback for the DeathChatter application
 * Handles bleep sounds when EMF or temperature spikes are detected
 */
public class SoundManager {
    
    private AudioClip bleepSound;
    private boolean soundEnabled = true;
    private boolean speechEnabled = true;
    private final int sampleRate = 44100;
    private final int bitDepth = 16;
    
    public SoundManager() {
        initializeAudio();
    }
    
    /**
     * Initialize audio resources
     */
    private void initializeAudio() {
        try {
            // Try to load a bleep sound file, or create programmatically
            URL bleepUrl = getClass().getResource("/sounds/bleep.wav");
            if (bleepUrl != null) {
                bleepSound = new AudioClip(bleepUrl.toString());
            } else {
                // Create a programmatic bleep sound if no file is available
                createProgrammaticBleep();
            }
            System.out.println("Sound system initialized");
        } catch (Exception e) {
            System.err.println("Could not initialize audio: " + e.getMessage());
            createProgrammaticBleep();
        }
    }
    
    /**
     * Create a simple programmatic bleep sound using JavaFX
     */
    private void createProgrammaticBleep() {
        try {
            // Generate a simple tone programmatically using Java Sound API
            generateToneSound(800, 0.2); // 800 Hz tone for 0.2 seconds
            System.out.println("Generated programmatic bleep sound");
            
        } catch (Exception e) {
            System.err.println("Could not create programmatic bleep: " + e.getMessage());
        }
    }
    
    /**
     * Generate a tone sound programmatically
     */
    private void generateToneSound(double frequency, double duration) {
        try {
            // Calculate number of samples
            int samples = (int) (sampleRate * duration);
            byte[] buffer = new byte[samples * 2]; // 16-bit = 2 bytes per sample
            
            // Generate sine wave
            for (int i = 0; i < samples; i++) {
                double time = (double) i / sampleRate;
                double amplitude = 0.3; // 30% volume
                short sample = (short) (amplitude * Short.MAX_VALUE * Math.sin(2 * Math.PI * frequency * time));
                
                // Little endian format
                buffer[i * 2] = (byte) (sample & 0xff);
                buffer[i * 2 + 1] = (byte) ((sample >> 8) & 0xff);
            }
            
            // Create audio format
            AudioFormat format = new AudioFormat(sampleRate, bitDepth, 1, true, false);
            
            // Create audio input stream
            ByteArrayInputStream bais = new ByteArrayInputStream(buffer);
            AudioInputStream audioInputStream = new AudioInputStream(bais, format, samples);
            
            // Play the sound using a separate thread
            playGeneratedSound(audioInputStream, format);
            
        } catch (Exception e) {
            System.err.println("Error generating tone: " + e.getMessage());
        }
    }
    
    /**
     * Play generated sound using Java Sound API
     */
    private void playGeneratedSound(AudioInputStream audioInputStream, AudioFormat format) {
        Thread soundThread = new Thread(() -> {
            try {
                DataLine.Info info = new DataLine.Info(Clip.class, format);
                Clip clip = (Clip) AudioSystem.getLine(info);
                clip.open(audioInputStream);
                clip.start();
                
                // Wait for the clip to finish
                while (clip.isRunning()) {
                    Thread.sleep(10);
                }
                
                clip.close();
            } catch (Exception e) {
                System.err.println("Error playing generated sound: " + e.getMessage());
            }
        });
        soundThread.setDaemon(true);
        soundThread.start();
    }
    
    /**
     * Play the bleep sound when a spike is detected
     */
    public void playBleep() {
        if (!soundEnabled) {
            return;
        }
        
        try {
            if (bleepSound != null) {
                // Stop any currently playing bleep before starting new one
                bleepSound.stop();
                bleepSound.play();
            } else {
                // Fallback to system beep
                playSystemBeep();
            }
        } catch (Exception e) {
            System.err.println("Error playing bleep sound: " + e.getMessage());
            playSystemBeep();
        }
    }
    
    /**
     * Play bleep sound and speak the detected word
     */
    public void playBleepAndSpeak(String word) {
        // Play the bleep sound first
        playBleep();
        
        // Then speak the word
        speakWord(word);
    }
    
    /**
     * Play a system beep as fallback
     */
    private void playSystemBeep() {
        try {
            // Use Java AWT Toolkit for system beep
            java.awt.Toolkit.getDefaultToolkit().beep();
        } catch (Exception e) {
            System.err.println("Could not play system beep: " + e.getMessage());
        }
    }
    
    /**
     * Enable or disable sound
     */
    public void setSoundEnabled(boolean enabled) {
        this.soundEnabled = enabled;
        System.out.println("Sound " + (enabled ? "enabled" : "disabled"));
    }
    
    /**
     * Enable or disable speech
     */
    public void setSpeechEnabled(boolean enabled) {
        this.speechEnabled = enabled;
        System.out.println("Speech " + (enabled ? "enabled" : "disabled"));
    }
    
    /**
     * Check if sound is enabled
     */
    public boolean isSoundEnabled() {
        return soundEnabled;
    }
    
    /**
     * Check if speech is enabled
     */
    public boolean isSpeechEnabled() {
        return speechEnabled;
    }
    
    /**
     * Set the volume for the bleep sound
     */
    public void setVolume(double volume) {
        if (bleepSound != null) {
            // Clamp volume between 0.0 and 1.0
            double clampedVolume = Math.max(0.0, Math.min(1.0, volume));
            bleepSound.setVolume(clampedVolume);
            System.out.println("Volume set to: " + (clampedVolume * 100) + "%");
        }
    }
    
    /**
     * Play a different sound for different types of spikes
     */
    public void playBleepForSensorType(String sensorType) {
        if (!soundEnabled) {
            return;
        }
        
        // Could implement different tones for different sensor types
        switch (sensorType.toUpperCase()) {
            case "EMF":
                playBleep(); // Standard bleep for EMF
                break;
            case "COLD SPOT":
            case "HOT SPOT":
                playBleep(); // Same bleep for temperature anomalies
                break;
            default:
                playBleep();
                break;
        }
    }
    
    /**
     * Clean up audio resources
     */
    public void cleanup() {
        try {
            if (bleepSound != null) {
                bleepSound.stop();
            }
            System.out.println("Audio resources cleaned up");
        } catch (Exception e) {
            System.err.println("Error cleaning up audio: " + e.getMessage());
        }
    }
    
    /**
     * Speak a word using Windows text-to-speech
     */
    private void speakWord(String word) {
        if (!speechEnabled) {
            return;
        }
        
        Thread speechThread = new Thread(() -> {
            try {
                // Use Windows PowerShell to access text-to-speech
                String command = String.format(
                    "powershell -Command \"Add-Type -AssemblyName System.Speech; " +
                    "(New-Object System.Speech.Synthesis.SpeechSynthesizer).Speak('%s')\"",
                    word.replace("'", "''") // Escape single quotes
                );
                
                ProcessBuilder pb = new ProcessBuilder("cmd", "/c", command);
                pb.redirectErrorStream(true);
                pb.start(); // Start the process without waiting
                
                System.out.println("Speaking: " + word);
                
            } catch (Exception e) {
                System.err.println("Error with text-to-speech: " + e.getMessage());
                // Fallback: just print the word prominently
                System.out.println("*** SPEAKING: " + word + " ***");
            }
        });
        speechThread.setDaemon(true);
        speechThread.start();
    }
    
    /**
     * Speak a word with a specific voice rate and volume
     */
    public void speakWordWithSettings(String word, int rate, int volume) {
        if (!speechEnabled) {
            return;
        }
        
        // Clamp values before passing to thread
        final int finalRate = Math.max(-10, Math.min(10, rate)); // -10 to 10
        final int finalVolume = Math.max(0, Math.min(100, volume)); // 0 to 100
        
        Thread speechThread = new Thread(() -> {
            try {
                String command = String.format(
                    "powershell -Command \"Add-Type -AssemblyName System.Speech; " +
                    "$synth = New-Object System.Speech.Synthesis.SpeechSynthesizer; " +
                    "$synth.Rate = %d; " +
                    "$synth.Volume = %d; " +
                    "$synth.Speak('%s')\"",
                    finalRate, finalVolume, word.replace("'", "''")
                );
                
                ProcessBuilder pb = new ProcessBuilder("cmd", "/c", command);
                pb.redirectErrorStream(true);
                pb.start(); // Start the process without waiting
                
                System.out.println("Speaking with settings - Rate: " + finalRate + ", Volume: " + finalVolume + ", Word: " + word);
                
            } catch (Exception e) {
                System.err.println("Error with custom TTS settings: " + e.getMessage());
                speakWord(word); // Fallback to basic speech
            }
        });
        speechThread.setDaemon(true);
        speechThread.start();
    }
    
    /**
     * Play bell sound for atmospheric pressure changes
     */
    public void playBellSound() {
        if (!soundEnabled) {
            return;
        }
        
        Thread bellThread = new Thread(() -> {
            try {
                // Try to load and play bell.mp3
                URL bellUrl = getClass().getResource("/bell.mp3");
                if (bellUrl != null) {
                    AudioClip bellClip = new AudioClip(bellUrl.toString());
                    bellClip.play();
                    System.out.println("Playing atmospheric pressure bell sound");
                } else {
                    System.err.println("Bell sound file not found, creating synthetic bell sound");
                    // Create a synthetic bell sound as fallback
                    createSyntheticBellSound();
                }
            } catch (Exception e) {
                System.err.println("Error playing bell sound: " + e.getMessage());
                // Fallback to a simple beep
                playBleep();
            }
        });
        bellThread.setDaemon(true);
        bellThread.start();
    }
    
    /**
     * Create a synthetic bell sound using audio synthesis
     */
    private void createSyntheticBellSound() {
        try {
            int duration = 1000; // 1 second
            int samples = sampleRate * duration / 1000;
            byte[] buffer = new byte[samples * 2];
            
            for (int i = 0; i < samples; i++) {
                double time = (double) i / sampleRate;
                
                // Bell-like sound using multiple frequencies with decay
                double amplitude = Math.exp(-time * 3); // Exponential decay
                double bellTone = Math.sin(2 * Math.PI * 523.25 * time) * 0.6; // C5 note
                double overtone1 = Math.sin(2 * Math.PI * 659.25 * time) * 0.3; // E5 note  
                double overtone2 = Math.sin(2 * Math.PI * 783.99 * time) * 0.1; // G5 note
                
                double sample = (bellTone + overtone1 + overtone2) * amplitude * 0.7;
                
                // Convert to 16-bit
                short shortSample = (short) (sample * Short.MAX_VALUE);
                buffer[i * 2] = (byte) (shortSample & 0xFF);
                buffer[i * 2 + 1] = (byte) ((shortSample >> 8) & 0xFF);
            }
            
            // Play the synthesized bell sound
            playAudioBuffer(buffer);
            
        } catch (Exception e) {
            System.err.println("Error creating synthetic bell sound: " + e.getMessage());
        }
    }
    
    /**
     * Play audio buffer using SourceDataLine
     */
    private void playAudioBuffer(byte[] buffer) {
        try {
            AudioFormat format = new AudioFormat(sampleRate, bitDepth, 1, true, false);
            DataLine.Info info = new DataLine.Info(SourceDataLine.class, format);
            
            SourceDataLine line = (SourceDataLine) AudioSystem.getLine(info);
            line.open(format);
            line.start();
            line.write(buffer, 0, buffer.length);
            line.drain();
            line.close();
        } catch (Exception e) {
            System.err.println("Error playing audio buffer: " + e.getMessage());
        }
    }
}