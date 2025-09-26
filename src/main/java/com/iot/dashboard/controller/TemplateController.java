package com.iot.dashboard.controller;

import com.iot.dashboard.dto.TemplateDto;
import com.iot.dashboard.model.Template;
import com.iot.dashboard.model.User;
import com.iot.dashboard.repository.UserRepository;
import com.iot.dashboard.service.TemplateService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/templates")
public class TemplateController {

    private final TemplateService service;
    private final UserRepository userRepository;

    public TemplateController(TemplateService service, UserRepository userRepository) {
        this.service = service;
        this.userRepository = userRepository;
    }

    // ✅ Create or update template
    @PostMapping
    public ResponseEntity<Template> saveTemplate(@RequestBody TemplateDto dto, Principal principal) {
        UUID userId = getUserIdFromPrincipal(principal);
        Template saved = service.saveTemplateWithWidgets(dto, userId);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all templates of user
    @GetMapping
    public List<Template> list(Principal principal) {
        UUID userId = getUserIdFromPrincipal(principal);
        return service.getTemplatesByUser(userId);
    }

    // ✅ Get single template by templateId
    @GetMapping("/{templateId}")
    public ResponseEntity<Template> getTemplate(@PathVariable String templateId, Principal principal) {
        UUID userId = getUserIdFromPrincipal(principal);
        return ResponseEntity.ok(service.getTemplateById(templateId, userId));
    }

    // ✅ Delete template by templateId
    @DeleteMapping("/{templateId}")
    public ResponseEntity<?> deleteTemplate(@PathVariable String templateId, Principal principal) {
        boolean deleted = service.deleteTemplate(templateId, principal.getName());
        if (deleted) {
            return ResponseEntity.noContent().build(); // 204
        } else {
            return ResponseEntity.notFound().build(); // 404
        }
    }

    // Helper to get userId from JWT principal
    private UUID getUserIdFromPrincipal(Principal principal) {
        String principalName = principal.getName();
        User user = userRepository.findByUsername(principalName)
                .or(() -> userRepository.findByEmail(principalName))
                .orElseThrow(() -> new RuntimeException("User not found"));
        return user.getId(); // UUID
    }
}
