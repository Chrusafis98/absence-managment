package gr.techpro.absence.controller;

import gr.techpro.absence.dto.request.AbsenceRequest;
import gr.techpro.absence.dto.request.JustifyRequest;
import gr.techpro.absence.dto.response.AbsenceResponse;
import gr.techpro.absence.service.AbsenceService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/absences")
@Tag(name = "Absence Management", description = "APIs for managing student absences")
public class AbsenceController {

    private final AbsenceService absenceService;

    public AbsenceController(AbsenceService absenceService) {
        this.absenceService = absenceService;
    }

    //Record absence/attendance
    @PostMapping
    public AbsenceResponse recordAbsence(@Valid @RequestBody AbsenceRequest request) {
        return absenceService.recordAbsence(request);
    }

    //Get absence record by id
    @GetMapping("/{id}")
    public AbsenceResponse getAbsence(@PathVariable Long id) {
        return absenceService.getAbsence(id);
    }

    //Justify/unjustify absence
    @PatchMapping("/{id}/justify")
    public AbsenceResponse justifyAbsence(@PathVariable Long id, @Valid @RequestBody JustifyRequest request) {
        return absenceService.justifyAbsence(id, request);
    }

    //Query absences with filters
    @GetMapping
    public List<AbsenceResponse> queryAbsences(@RequestParam(required = false) Long studentId,
                                               @RequestParam(required = false) Long moduleId,
                                               @RequestParam(required = false) Long sessionId) {
        return absenceService.queryAbsences(studentId, moduleId, sessionId);
    }
   
}
