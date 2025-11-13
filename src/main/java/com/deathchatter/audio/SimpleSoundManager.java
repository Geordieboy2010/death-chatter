package com.deathchatter.audio;

import javax.sound.sampled.*;
import java.io.ByteArrayInputStream;

/**
 * Simple sound manager for console version (no JavaFX dependencies)
 */
public class SimpleSoundManager {
    
    private boolean soundEnabled = true;
    private boolean speechEnabled = true;
    private final int sampleRate = 44100;
    private final int bitDepth = 16;
    
    public SimpleSoundManager() {
        initializeAudio();
    }
    
    private void initializeAudio() {
        try {
            createProgrammaticBleep();
            System.out.println("Simple sound system initialized (console mode)");
        } catch (Exception e) {
            System.err.println("Could not initialize audio: " + e.getMessage());
        }
    }
    
    private void createProgrammaticBleep() {
        try {
            generateToneSound(800, 0.2);
            System.out.println("Generated programmatic bleep sound");
        } catch (Exception e) {
            System.err.println("Could not create programmatic bleep: " + e.getMessage());
        }
    }
    
    private void generateToneSound(double frequency, double duration) {
        try {
            int samples = (int) (sampleRate * duration);
            byte[] buffer = new byte[samples * 2];
            
            for (int i = 0; i < samples; i++) {
                double time = (double) i / sampleRate;
                double amplitude = 0.3;
                short sample = (short) (amplitude * Short.MAX_VALUE * Math.sin(2 * Math.PI * frequency * time));
                
                buffer[i * 2] = (byte) (sample & 0xff);
                buffer[i * 2 + 1] = (byte) ((sample >> 8) & 0xff);
            }
            
            AudioFormat format = new AudioFormat(sampleRate, bitDepth, 1, true, false);
            ByteArrayInputStream bais = new ByteArrayInputStream(buffer);
            AudioInputStream audioInputStream = new AudioInputStream(bais, format, samples);
            
            playGeneratedSound(audioInputStream, format);
            
        } catch (Exception e) {
            System.err.println("Error generating tone: " + e.getMessage());
        }
    }
    
    private void playGeneratedSound(AudioInputStream audioInputStream, AudioFormat format) {
        Thread soundThread = new Thread(() -> {
            try {
                DataLine.Info info = new DataLine.Info(Clip.class, format);
                Clip clip = (Clip) AudioSystem.getLine(info);
                clip.open(audioInputStream);
                clip.start();
                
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
    
    public void playBleep() {
        if (!soundEnabled) {
            return;
        }
        
        try {
            generateToneSound(800, 0.2);
        } catch (Exception e) {
            System.err.println("Error playing bleep sound: " + e.getMessage());
            playSystemBeep();
        }
    }
    
    public void playBleepAndSpeak(String word) {
        playBleep();
        speakWord(word);
    }
    
    private void playSystemBeep() {
        try {
            java.awt.Toolkit.getDefaultToolkit().beep();
        } catch (Exception e) {
            System.err.println("Could not play system beep: " + e.getMessage());
        }
    }
    
    private void speakWord(String word) {
        if (!speechEnabled) {
            return;
        }
        
        Thread speechThread = new Thread(() -> {
            try {
                String command = String.format(
                    "powershell -Command \"Add-Type -AssemblyName System.Speech; " +
                    "(New-Object System.Speech.Synthesis.SpeechSynthesizer).Speak('%s')\"",
                    word.replace("'", "''")
                );
                
                ProcessBuilder pb = new ProcessBuilder("cmd", "/c", command);
                pb.redirectErrorStream(true);
                pb.start();
                
                System.out.println("Speaking: " + word);
                
            } catch (Exception e) {
                System.err.println("Error with text-to-speech: " + e.getMessage());
                System.out.println("*** SPEAKING: " + word + " ***");
            }
        });
        speechThread.setDaemon(true);
        speechThread.start();
    }
    
    public void setSpeechEnabled(boolean enabled) {
        this.speechEnabled = enabled;
        System.out.println("Speech " + (enabled ? "enabled" : "disabled"));
    }
    
    public void setSoundEnabled(boolean enabled) {
        this.soundEnabled = enabled;
        System.out.println("Sound " + (enabled ? "enabled" : "disabled"));
    }
    
    public boolean isSpeechEnabled() {
        return speechEnabled;
    }
    
    public boolean isSoundEnabled() {
        return soundEnabled;
    }
    
    public void cleanup() {
        System.out.println("Simple audio resources cleaned up");
    }
}