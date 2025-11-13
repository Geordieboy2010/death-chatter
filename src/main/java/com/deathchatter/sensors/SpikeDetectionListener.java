package com.deathchatter.sensors;

/**
 * Interface for handling spike detection events from sensors
 */
@FunctionalInterface
public interface SpikeDetectionListener {
    /**
     * Called when a sensor spike is detected
     * 
     * @param sensorType The type of sensor that detected the spike (EMF, Temperature)
     * @param value The measured value that triggered the spike
     */
    void onSpikeDetected(String sensorType, double value);
}