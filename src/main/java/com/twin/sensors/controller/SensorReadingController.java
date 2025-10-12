package com.twin.sensors.controller;

import com.twin.sensors.model.SensorReading;
import com.twin.sensors.repository.SensorReadingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/readings")
public class SensorReadingController {

    @Autowired
    private SensorReadingRepository sensorReadingRepository;

    // GET /api/readings - retorna todas as leituras
    @GetMapping
    public List<SensorReading> getAllReadings() {
        return sensorReadingRepository.findAll();
    }

    // GET /api/readings/{sensorName} - histórico de um sensor específico
    @GetMapping("/{sensorName}")
    public List<SensorReading> getReadingsBySensor(@PathVariable String sensorName) {
        return sensorReadingRepository.findBySensorNameOrderByTimestampDesc(sensorName);
    }

    // POST /api/readings - insere uma nova leitura
    @PostMapping
    public SensorReading createReading(@RequestBody SensorReading reading) {
        reading.setTimestamp(LocalDateTime.now()); // define o timestamp automaticamente
        return sensorReadingRepository.save(reading);
    }
}
