package com.twin.sensors.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class SensorReading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sensorName;

    @Column(name = "sensor_value") // evita conflito com palavra reservada
    private double value;

    private String unit;
    private String status;
    private LocalDateTime timestamp;

    public SensorReading() {}

    public SensorReading(String sensorName, double value, String unit, String status, LocalDateTime timestamp) {
        this.sensorName = sensorName;
        this.value = value;
        this.unit = unit;
        this.status = status;
        this.timestamp = timestamp;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public String getSensorName() {
        return sensorName;
    }

    public void setSensorName(String sensorName) {
        this.sensorName = sensorName;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
