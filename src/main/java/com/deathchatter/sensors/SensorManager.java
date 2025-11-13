package com.deathchatter.sensors;

/**
 * Manages all sensor operations for the DeathChatter application
 * Coordinates EMF and Temperature sensors for paranormal activity detection
 */
public class SensorManager {
    
    private EMFSensor emfSensor;
    private TemperatureSensor temperatureSensor;
    private SpikeDetectionListener spikeListener;
    private boolean isMonitoring = false;
    
    public SensorManager() {
        emfSensor = new EMFSensor();
        temperatureSensor = new TemperatureSensor();
    }
    
    /**
     * Set the spike detection listener for all sensors
     */
    public void setSpikeDetectionListener(SpikeDetectionListener listener) {
        this.spikeListener = listener;
    }
    
    /**
     * Start monitoring all sensors
     */
    public void startMonitoring() {
        if (isMonitoring) {
            System.out.println("Sensors are already monitoring");
            return;
        }
        
        if (spikeListener == null) {
            System.err.println("No spike detection listener set");
            return;
        }
        
        isMonitoring = true;
        
        // Start all sensors
        emfSensor.startMonitoring(spikeListener);
        temperatureSensor.startMonitoring(spikeListener);
        
        System.out.println("All sensors started monitoring for paranormal activity");
    }
    
    /**
     * Stop monitoring all sensors
     */
    public void stopMonitoring() {
        if (!isMonitoring) {
            System.out.println("Sensors are not currently monitoring");
            return;
        }
        
        isMonitoring = false;
        
        // Stop all sensors
        emfSensor.stopMonitoring();
        temperatureSensor.stopMonitoring();
        
        System.out.println("All sensors stopped monitoring");
    }
    
    /**
     * Get current EMF reading
     */
    public double getCurrentEMF() {
        return emfSensor.getCurrentEMF();
    }
    
    /**
     * Get current temperature reading
     */
    public double getCurrentTemperature() {
        return temperatureSensor.getCurrentTemperature();
    }
    
    /**
     * Get temperature difference from baseline
     */
    public double getTemperatureDifference() {
        return temperatureSensor.getTemperatureDifference();
    }
    
    /**
     * Check if sensors are currently monitoring
     */
    public boolean isMonitoring() {
        return isMonitoring;
    }
    
    /**
     * Get sensor status information
     */
    public String getSensorStatus() {
        if (!isMonitoring) {
            return "OFFLINE";
        }
        
        return String.format("EMF: %.2f mG | Temp: %.1f°C (Δ%.1f°C)", 
                           getCurrentEMF(), 
                           getCurrentTemperature(),
                           getTemperatureDifference());
    }
}