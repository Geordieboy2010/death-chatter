package com.deathchatter.sensors;

import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Simulates EMF (Electromagnetic Field) sensor readings
 * In a real implementation, this would interface with actual hardware sensors
 */
public class EMFSensor {
    
    private static final double BASELINE_EMF = 0.1; // Normal EMF level in mG (milligauss)
    private static final double SPIKE_THRESHOLD = 2.0; // Spike threshold in mG
    private static final double MAX_EMF = 10.0; // Maximum possible reading
    
    private final Random random = new Random();
    private ScheduledExecutorService executor;
    private SpikeDetectionListener listener;
    private boolean isMonitoring = false;
    
    // Simulation variables
    private double currentEMF = BASELINE_EMF;
    private long lastSpikeTime = 0;
    private static final long MIN_SPIKE_INTERVAL = 5000; // Minimum 5 seconds between spikes
    
    /**
     * Start monitoring EMF levels
     */
    public void startMonitoring(SpikeDetectionListener listener) {
        this.listener = listener;
        this.isMonitoring = true;
        
        executor = Executors.newSingleThreadScheduledExecutor();
        
        // Schedule EMF readings every 100ms
        executor.scheduleAtFixedRate(this::readEMFLevel, 0, 100, TimeUnit.MILLISECONDS);
        
        System.out.println("EMF sensor monitoring started");
    }
    
    /**
     * Stop monitoring EMF levels
     */
    public void stopMonitoring() {
        isMonitoring = false;
        if (executor != null && !executor.isShutdown()) {
            executor.shutdown();
        }
        System.out.println("EMF sensor monitoring stopped");
    }
    
    /**
     * Simulate EMF reading from device sensors
     */
    private void readEMFLevel() {
        if (!isMonitoring) return;
        
        // Simulate natural EMF fluctuations
        double fluctuation = (random.nextGaussian() * 0.1);
        currentEMF = Math.max(0, Math.min(MAX_EMF, BASELINE_EMF + fluctuation));
        
        // Randomly generate spikes (paranormal activity simulation)
        if (shouldGenerateSpike()) {
            generateEMFSpike();
        }
        
        // Check for spike detection
        if (currentEMF > SPIKE_THRESHOLD && listener != null) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastSpikeTime > MIN_SPIKE_INTERVAL) {
                lastSpikeTime = currentTime;
                listener.onSpikeDetected("EMF", currentEMF);
            }
        }
    }
    
    /**
     * Determine if a spike should be generated based on probability
     */
    private boolean shouldGenerateSpike() {
        // 0.1% chance per reading (about once every 10 seconds on average)
        return random.nextDouble() < 0.001;
    }
    
    /**
     * Generate an artificial EMF spike
     */
    private void generateEMFSpike() {
        // Generate spike between threshold and maximum
        double spikeIntensity = SPIKE_THRESHOLD + (random.nextDouble() * (MAX_EMF - SPIKE_THRESHOLD));
        currentEMF = spikeIntensity;
        
        System.out.printf("EMF Spike Generated: %.2f mG%n", currentEMF);
    }
    
    /**
     * Get the current EMF reading
     */
    public double getCurrentEMF() {
        return currentEMF;
    }
    
    /**
     * Check if the sensor is currently monitoring
     */
    public boolean isMonitoring() {
        return isMonitoring;
    }
}