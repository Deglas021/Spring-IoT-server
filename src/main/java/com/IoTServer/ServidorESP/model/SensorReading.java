package com.IoTServer.ServidorESP.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter@Setter
@AllArgsConstructor@NoArgsConstructor
public class SensorReading {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private SensorType sensorType;
	private double value;
	private LocalDateTime timestamp;
	private Device device;
}
