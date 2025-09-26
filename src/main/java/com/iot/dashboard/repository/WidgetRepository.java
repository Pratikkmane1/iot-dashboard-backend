package com.iot.dashboard.repository;

import com.iot.dashboard.model.Widget;
import com.iot.dashboard.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface WidgetRepository extends JpaRepository<Widget, Long> {
    // Option 1: query by Template object
    List<Widget> findByTemplate(Template template);

    // Option 2: query by Template UUID
    List<Widget> findByTemplate_Id(UUID templateId);
}
