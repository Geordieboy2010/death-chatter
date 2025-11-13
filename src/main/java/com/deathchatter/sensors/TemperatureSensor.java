package com.deathchatter.sensors;

import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Simulates temperature sensor readings for paranormal activity detection
 * Cold spots and temperature fluctuations are often associated with spiritual activity
 */
public class TemperatureSensor {
    
    private static final double BASELINE_TEMP = 20.0; // Normal room temperature in Celsius
    private static final double COLD_SPIKE_THRESHOLD = -3.0; // 3°C drop from baseline
    private static final double HOT_SPIKE_THRESHOLD = 5.0; // 5°C rise from baseline
    private static final double MIN_TEMP = -10.0; // Minimum possible temperature
    private static final double MAX_TEMP = 50.0; // Maximum possible temperature
    
    private final Random random = new Random();
    private ScheduledExecutorService executor;
    private SpikeDetectionListener listener;
    private boolean isMonitoring = false;
    
    // Simulation variables
    private double currentTemp = BASELINE_TEMP;
    private double baselineTemp = BASELINE_TEMP;
    private long lastSpikeTime = 0;
    private static final long MIN_SPIKE_INTERVAL = 7000; // Minimum 7 seconds between spikes
    
    /**
     * Start monitoring temperature levels
     */
    public void startMonitoring(SpikeDetectionListener listener) {
        this.listener = listener;
        this.isMonitoring = true;
        
        // Set baseline temperature with some variation
        baselineTemp = BASELINE_TEMP + (random.nextGaussian() * 2.0);
        currentTemp = baselineTemp;
        
        executor = Executors.newSingleThreadScheduledExecutor();
        
        // Schedule temperature readings every 200ms
        executor.scheduleAtFixedRate(this::readTemperature, 0, 200, TimeUnit.MILLISECONDS);
        
        System.out.println("Temperature sensor monitoring started - Baseline: " + String.format("%.1f°C", baselineTemp));
    }
    
    /**
     * Stop monitoring temperature levels
     */
    public void stopMonitoring() {
        isMonitoring = false;
        if (executor != null && !executor.isShutdown()) {
            executor.shutdown();
        }
        System.out.println("Temperature sensor monitoring stopped");
    }
    
    /**
     * Simulate temperature reading from device sensors
     */
    private void readTemperature() {
        if (!isMonitoring) return;
        
        // Simulate natural temperature fluctuations (±0.5°C)
        double fluctuation = (random.nextGaussian() * 0.5);
        currentTemp = Math.max(MIN_TEMP, Math.min(MAX_TEMP, baselineTemp + fluctuation));
        
        // Randomly generate temperature anomalies (paranormal activity)
        if (shouldGenerateAnomaly()) {
            generateTemperatureAnomaly();
        }
        
        // Check for significant temperature changes
        double tempDifference = currentTemp - baselineTemp;
        if ((tempDifference <= COLD_SPIKE_THRESHOLD || tempDifference >= HOT_SPIKE_THRESHOLD) && listener != null) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastSpikeTime > MIN_SPIKE_INTERVAL) {
                lastSpikeTime = currentTime;
                String spikeType = tempDifference <= COLD_SPIKE_THRESHOLD ? "COLD SPOT" : "HOT SPOT";
                listener.onSpikeDetected(spikeType, currentTemp);
            }
        }
    }
    
    /**
     * Determine if a temperature anomaly should be generated
     */
    private boolean shouldGenerateAnomaly() {
        // 0.08% chance per reading (about once every 12-15 seconds on average)
        return random.nextDouble() < 0.0008;
    }
    
    /**
     * Generate an artificial temperature anomaly
     */
    private void generateTemperatureAnomaly() {
        boolean isColdSpot = random.nextBoolean();
        
        if (isColdSpot) {
            // Generate cold spot (common in paranormal activity)
            double coldDrop = COLD_SPIKE_THRESHOLD + (random.nextDouble() * -5.0); // -3°C to -8°C drop
            currentTemp = Math.max(MIN_TEMP, baselineTemp + coldDrop);
            System.out.printf("Cold Spot Generated: %.1f°C (%.1f°C drop)%n", currentTemp, coldDrop);
        } else {
            // Generate hot spot (less common but possible)
            double heatRise = HOT_SPIKE_THRESHOLD + (random.nextDouble() * 5.0); // +5°C to +10°C rise
            currentTemp = Math.min(MAX_TEMP, baselineTemp + heatRise);
            System.out.printf("Hot Spot Generated: %.1f°C (%.1f°C rise)%n", currentTemp, heatRise);
        }
    }
    
    /**
     * Get the current temperature reading
     */
    public double getCurrentTemperature() {
        return currentTemp;
    }
    
    /**
     * Get the baseline temperature
     */
    public double getBaselineTemperature() {
        return baselineTemp;
    }
    
    /**
     * Get the temperature difference from baseline
     */
    public double getTemperatureDifference() {
        return currentTemp - baselineTemp;
    }
    
    /**
     * Check if the sensor is currently monitoring
     */
    public boolean isMonitoring() {
        return isMonitoring;
    }
}