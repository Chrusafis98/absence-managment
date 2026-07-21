package gr.techpro.absence.service;

import gr.techpro.absence.dto.request.AbsenceRequest;
import gr.techpro.absence.dto.request.JustifyRequest;
import gr.techpro.absence.dto.response.AbsenceResponse;
import gr.techpro.absence.entity.Absence;
import gr.techpro.absence.entity.Enrollment;
import gr.techpro.absence.entity.Session;
import gr.techpro.absence.exception.AbsenceConflictException;
import gr.techpro.absence.exception.ResourceNotFoundException;
import gr.techpro.absence.mappers.AbsenceMapper;
import gr.techpro.absence.repository.AbsenceRepository;
import gr.techpro.absence.repository.EnrollmentRepository;
import gr.techpro.absence.repository.SessionRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AbsenceService {

    private final AbsenceRepository absenceRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final SessionRepository sessionRepository;
    private final AbsenceMapper absenceMapper;
    
    public AbsenceService(AbsenceRepository absenceRepository, EnrollmentRepository enrollmentRepository, SessionRepository sessionRepository) {
        this.absenceRepository = absenceRepository;
        this.enrollmentRepository = enrollmentRepository;
        this.sessionRepository = sessionRepository;
        this.absenceMapper = new AbsenceMapper();
    }

    public AbsenceResponse recordAbsence(AbsenceRequest request) {
        Enrollment enrollment = enrollmentRepository.findById(request.getEnrollmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found with id: " + request.getEnrollmentId()));
        Session session = sessionRepository.findById(request.getSessionId())
                .orElseThrow(() -> new ResourceNotFoundException("Session not found with id: " + request.getSessionId()));

        if (!enrollment.getModule().getId().equals(session.getModule().getId())) {
            throw new AbsenceConflictException("Enrollment and Session do not belong to the same module.");
        }

        if (absenceRepository.existsByEnrollmentAndSession(enrollment, session)) {
            throw new AbsenceConflictException("An absence record already exists for this enrollment and session.");
        }

        Absence absence = absenceMapper.toEntity(request, enrollment, session);
        absence.setRecordedAt(java.time.LocalDateTime.now());
        absence.setUpdatedAt(java.time.LocalDateTime.now());

        return absenceMapper.toResponse(absenceRepository.save(absence));
    }

    public AbsenceResponse getAbsence(Long id) {
        Absence absence = absenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Absence not found with id: " + id));
        return absenceMapper.toResponse(absence);
    }

    public AbsenceResponse justifyAbsence(Long id, JustifyRequest request) {
        Absence absence = absenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Absence not found with id: " + id));

        absence.setJustified(Boolean.TRUE.equals(request.getJustified()));
        absence.setJustification(request.getJustification());
        absence.setUpdatedAt(java.time.LocalDateTime.now());
        return absenceMapper.toResponse(absenceRepository.save(absence));
    }

    public List<AbsenceResponse> queryAbsences(Long studentId, Long moduleId, Long sessionId) {
        List<Absence> absences;
        if (studentId != null && moduleId != null) {
            absences = absenceRepository.findByEnrollmentStudentIdAndEnrollmentModuleId(studentId, moduleId);
        } else if (studentId != null) {
            absences = absenceRepository.findByEnrollmentStudentId(studentId);
        } else if (moduleId != null) {
            absences = absenceRepository.findByEnrollmentModuleId(moduleId);
        } else {
            absences = absenceRepository.findBySessionId(sessionId);
        }

        return absences.stream()
                .map(absenceMapper::toResponse)
                .collect(Collectors.toList());
    }

    
   
}
