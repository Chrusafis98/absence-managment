package gr.techpro.absence.controller;

import gr.techpro.absence.dto.request.SessionRequest;
import gr.techpro.absence.dto.response.SessionResponse;
import gr.techpro.absence.service.SessionService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/sessions")
@Tag(name = "Session Management", description = "APIs for managing sessions")
public class SessionController {

    private final SessionService sessionService;

    public SessionController(SessionService sessionService) {
        this.sessionService = sessionService;
    }

    @PostMapping("/{id}/sessions")
    public ResponseEntity<SessionResponse> createSession(@PathVariable Long id, @Valid @RequestBody SessionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sessionService.createSession(id, request));
    }

    @GetMapping("/{id}/sessions")
    public ResponseEntity<List<SessionResponse>> getSessionsByModule(@PathVariable Long id,
                                                                     @RequestParam(required = false) LocalDate from,
                                                                     @RequestParam(required = false) LocalDate to) {
        return ResponseEntity.ok(sessionService.getSessionsByModule(id, from, to));
    }
}
