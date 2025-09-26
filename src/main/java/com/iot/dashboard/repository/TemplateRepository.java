package com.iot.dashboard.repository;

import com.iot.dashboard.model.Template;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TemplateRepository extends JpaRepository<Template, UUID> {

    // Get all templates for a user
    List<Template> findByUserId(UUID userId);

    // Find template by external templateId (string field in entity)
    Optional<Template> findByTemplateId(String templateId);
}
