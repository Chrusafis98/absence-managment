package gr.techpro.absence.controller;

import gr.techpro.absence.dto.response.AbsenceSummaryResponse;
import gr.techpro.absence.dto.response.AtRiskStudentResponse;
import gr.techpro.absence.dto.response.ModuleStatsResponse;
import gr.techpro.absence.service.ReportService;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@Tag(name = "Report Management", description = "APIs for generating reports on student absences and module statistics")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/student/{studentId}/module/{moduleId}")

    public AbsenceSummaryResponse getAbsenceSummary(@PathVariable Long studentId, @PathVariable Long moduleId) {
        return reportService.getAbsenceSummary(studentId, moduleId);
    }

    @GetMapping("/module/{moduleId}/at-risk")
    public List<AtRiskStudentResponse> getAtRiskStudents(@PathVariable Long moduleId, @RequestParam(required=false) double threshold) {

        return reportService.getAtRiskStudents(moduleId, threshold);
    }

    @GetMapping("/module/{moduleId}/stats")
    public ModuleStatsResponse getModuleAbsenceStats(@PathVariable Long moduleId) {
        return reportService.getModuleStats(moduleId);
    }

   
}
