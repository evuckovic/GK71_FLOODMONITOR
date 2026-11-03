package com.example.floodmonitor.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Measurement {
    private Instant timestamp;
    private double waterLevel;
    private double flowRate;
    private double rainfall;
    private double temperature;
    private int batteryLevel;
    private StationStatus status;
    private WarningLevel warningLevel;
}