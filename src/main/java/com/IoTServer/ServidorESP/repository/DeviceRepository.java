package com.IoTServer.ServidorESP.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.IoTServer.ServidorESP.model.Device;

public interface DeviceRepository extends JpaRepository<Device, Long> {

}
