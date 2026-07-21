package gr.techpro.absence.controller;

import gr.techpro.absence.dto.request.ModuleRequest;
import gr.techpro.absence.dto.response.ModuleResponse;
import gr.techpro.absence.enums.ModuleInstructorRole;
import gr.techpro.absence.service.ModuleService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/modules")
@Tag(name = "Module Management", description = "APIs for managing modules")
public class ModuleController {

    private final ModuleService moduleService;

    public ModuleController(ModuleService moduleService) {
        this.moduleService = moduleService;
    }

    @PostMapping
    public ResponseEntity<ModuleResponse> createModule(@Valid @RequestBody ModuleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(moduleService.createModule(request));
    }

    @GetMapping
    public ResponseEntity<List<ModuleResponse>> getAllModules() {
        return ResponseEntity.ok(moduleService.getAllModules());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModuleResponse> getModuleById(@PathVariable Long id) {
        return ResponseEntity.ok(moduleService.getModule(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModuleResponse> updateModule(@PathVariable Long id, @Valid @RequestBody ModuleRequest request) {
        return ResponseEntity.ok(moduleService.updateModule(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModule(@PathVariable Long id) {
        moduleService.deleteModule(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/sessions")
    public ResponseEntity<Void> addSessionToModule(@PathVariable Long id, @RequestParam String sessionDate) {
        moduleService.addSessionToModule(id, sessionDate);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{id}/sessions")
    public ResponseEntity<List<ModuleResponse>> getSessionsByModule1(@PathVariable Long id, @RequestParam String from, @RequestParam String to) {
        return ResponseEntity.ok(moduleService.getSessionsByModule(id, from, to));
    }

    @GetMapping("/{id}/sessions/{from}/{to}")
    public ResponseEntity<List<ModuleResponse>> getSessionsByModule(@PathVariable Long id, @PathVariable String from, @PathVariable String to) {
        return ResponseEntity.ok(moduleService.getSessionsByModule(id, from, to));
    }

    @PostMapping("/{moduleId}/instructors/{instructorId}")
    public ResponseEntity<Void> assignInstructorToModule(@PathVariable Long moduleId, @PathVariable Long instructorId, @RequestParam(required = false) ModuleInstructorRole role) {
        moduleService.assignInstructorToModule(moduleId, instructorId, role);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
