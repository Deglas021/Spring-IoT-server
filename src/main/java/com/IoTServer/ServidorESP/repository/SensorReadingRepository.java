package com.IoTServer.ServidorESP.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.repository.query.Param;

import com.IoTServer.ServidorESP.model.SensorReading;
import com.IoTServer.ServidorESP.model.SensorType;

public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {

    List<SensorReading> findTop20BySensorTypeOrderByTimestampDesc(SensorType sensorType);


    @Modifying
    @Transactional
    @Query(value = """
        DELETE FROM sensor_reading 
        WHERE sensor_type = :sensorType 
        AND id NOT IN (
            SELECT id FROM sensor_reading 
            WHERE sensor_type = :sensorType 
            ORDER BY timestamp DESC 
            LIMIT 20
        )
        """, nativeQuery = true)
    void deleteOldRecords(@Param("sensorType") String sensorType);

}
