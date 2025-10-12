package com.twin.sensors.repository;

import com.twin.sensors.model.SensorReading;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {

    // Busca todas as leituras de um sensor específico, ordenadas por timestamp decrescente
    List<SensorReading> findBySensorNameOrderByTimestampDesc(String sensorName);

}
