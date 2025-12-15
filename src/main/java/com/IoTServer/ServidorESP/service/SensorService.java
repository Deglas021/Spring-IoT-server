package com.IoTServer.ServidorESP.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.IoTServer.ServidorESP.model.Device;
import com.IoTServer.ServidorESP.model.SensorReading;
import com.IoTServer.ServidorESP.model.SensorType;
import com.IoTServer.ServidorESP.repository.SensorReadingRepository;

@Service
public class SensorService {

    @Autowired
    private SensorReadingRepository repository;

    public void addReading(SensorType type, Double value, Device device) {
        SensorReading reading = new SensorReading();
        reading.setSensorType(type);
        reading.setValue(value);
        reading.setTimestamp(LocalDateTime.now());
        reading.setDevice(device);

        repository.save(reading);

        
        repository.deleteOldRecords(type.name());
    }

    public List<SensorReading> getLast20(SensorType type) {
        return repository.findTop20BySensorTypeOrderByTimestampDesc(type);
    }
}

