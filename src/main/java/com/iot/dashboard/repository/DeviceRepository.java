package com.iot.dashboard.repository;

import com.iot.dashboard.model.Device;
import com.iot.dashboard.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface DeviceRepository extends JpaRepository<Device, Long> {
    // Find devices by Template object
    List<Device> findByTemplate(Template template);

    // If you still want to query by templateId (UUID)
    List<Device> findByTemplate_Id(UUID templateId);

    Optional<Device> findByDeviceId(String deviceId);
}
