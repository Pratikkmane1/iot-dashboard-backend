package com.iot.dashboard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "templates")
public class Template {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;  // Internal DB primary key

    @Column(unique = true, nullable = false, updatable = false)
    private String templateId;  // External template identifier

    @Column(unique = true, nullable = false, updatable = false)
    private String authToken;  // Auth token for device

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;  // ✅ Add this field

    @Column(name = "layout_json", columnDefinition = "TEXT")
    private String layoutJson; // JSON string of widgets

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private LocalDateTime createdAt;

    // Constructors
    public Template() {}

    public Template(String name, String description, String layoutJson, User user) {
        this.name = name;
        this.description = description;
        this.layoutJson = layoutJson;
        this.user = user;
        this.createdAt = LocalDateTime.now();
    }

    // Getters & Setters
    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getTemplateId() {
        return templateId;
    }

    public void setTemplateId(String templateId) {
        this.templateId = templateId;
    }

    public String getAuthToken() {
        return authToken;
    }

    public void setAuthToken(String authToken) {
        this.authToken = authToken;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {   // ✅ Getter
        return description;
    }

    public void setDescription(String description) {  // ✅ Setter
        this.description = description;
    }

    public String getLayoutJson() {
        return layoutJson;
    }

    public void setLayoutJson(String layoutJson) {
        this.layoutJson = layoutJson;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
