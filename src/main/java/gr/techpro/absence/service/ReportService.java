package gr.techpro.absence.service;

import gr.techpro.absence.dto.response.AbsenceSummaryResponse;
import gr.techpro.absence.dto.response.AtRiskStudentResponse;
import gr.techpro.absence.dto.response.ModuleStatsResponse;
import gr.techpro.absence.entity.Absence;
import gr.techpro.absence.entity.Enrollment;
import gr.techpro.absence.entity.Session;
import gr.techpro.absence.enums.AbsenceStatus;

import gr.techpro.absence.repository.AbsenceRepository;
import gr.techpro.absence.repository.EnrollmentRepository;
import gr.techpro.absence.repository.SessionRepository;

import java.util.Map;
import gr.techpro.absence.entity.Module;
import gr.techpro.absence.entity.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class ReportService {

    private final AbsenceRepository absenceRepository;
    private SessionRepository sessionRepository;
    private final EnrollmentRepository enrollmentRepository;

    public ReportService(AbsenceRepository absenceRepository, SessionRepository sessionRepository, EnrollmentRepository enrollmentRepository) {
        this.absenceRepository = absenceRepository;
        this.sessionRepository = sessionRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public AbsenceSummaryResponse getAbsenceSummary(Long studentId, Long moduleId) {
        List<Absence> absences = absenceRepository.findByEnrollmentStudentIdAndEnrollmentModuleId(studentId, moduleId);
        long totalSessions = sessionRepository.countByModuleId(moduleId);

        long attended = absences.stream()
                .filter(a -> a.getStatus() == AbsenceStatus.PRESENT)
                .count();

        long absent = absences.stream()
                .filter(a -> a.getStatus() == AbsenceStatus.ABSENT)
                .count();

        long justified = absences.stream()
                .filter(Absence::getJustified)
                .count();

        double absenceRate = totalSessions == 0
                ? 0
                : (absent * 100.0) / totalSessions;

        return new AbsenceSummaryResponse(
                studentId,
                moduleId,
                totalSessions,
                attended,
                absent,
                justified,
                absenceRate
        );
    }

    public List<AtRiskStudentResponse> getAtRiskStudents(Long moduleId, double threshold) {
        List<Enrollment> enrollments = enrollmentRepository.findEnrollmentsByModuleId(moduleId);

        long totalSessions = sessionRepository.countByModuleId(moduleId);
        List<AtRiskStudentResponse> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            long absentCount = absenceRepository.countByEnrollmentModuleIdAndStatus(
                    enrollment.getId(),
                    AbsenceStatus.ABSENT
            );  

            double absenceRate = totalSessions == 0
                    ? 0
                    : (absentCount * 100.0) / totalSessions;

            if (absenceRate > threshold){
                result.add(new AtRiskStudentResponse(
                        enrollment.getStudent().getId(),
                        enrollment.getStudent().getFirstName(),
                        enrollment.getStudent().getLastName(),
                        enrollment.getStudent().getStudentNumber(),
                        absenceRate
                ));
            }
        }
        return result;
    }

    public ModuleStatsResponse getModuleStats(Long moduleId) {
        
        Module module = enrollmentRepository.findEnrollmentsByModuleId(moduleId)
                        .get(0).getModule();
        
        List<Session> sessions = sessionRepository.findByModuleId(moduleId);

        long totalStudents = enrollmentRepository.findEnrollmentsByModuleId(moduleId).size();

        Session worstSession = null;
        double HighestRate = 0.0;

        for(Session session : sessions){

                List<Absence> absences = absenceRepository.findBySessionId(session.getId());
                long absent = absences.stream()
                        .filter(a -> a.getStatus() == AbsenceStatus.ABSENT)
                        .count();
                double rate = totalStudents == 0 ? 0 : (absent * 100.0) / totalStudents;

                if(rate > HighestRate){
                    HighestRate = rate;
                    worstSession = session;
                }
        }

        List<Absence> moduleAbsences = absenceRepository.findByEnrollmentModuleId(moduleId);

        Map<Student, Long> studentAbsences = moduleAbsences.stream()
                .filter(a -> a.getStatus() == AbsenceStatus.ABSENT)
                .collect(Collectors.groupingBy(a -> a.getEnrollment().getStudent(), Collectors.counting()));
        
        Student topStudent = null;
        long maxAbsences = 0;

        for (Map.Entry<Student, Long> entry : studentAbsences.entrySet()) {
            if (entry.getValue() > maxAbsences) {
                maxAbsences = entry.getValue();
                topStudent = entry.getKey();
            }
        }

        return new ModuleStatsResponse(
                module.getId(),
                module.getCode(),
                module.getTitle(),
                worstSession.getId(),
                worstSession.getTopic(),
                HighestRate,
                topStudent.getId(),
                topStudent.getFirstName() + " " + topStudent.getLastName(),
                maxAbsences
        );
    }
   
}
