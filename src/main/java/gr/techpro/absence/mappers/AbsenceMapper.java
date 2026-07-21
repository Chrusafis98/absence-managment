package gr.techpro.absence.mappers;

import gr.techpro.absence.dto.request.AbsenceRequest;
import gr.techpro.absence.dto.response.AbsenceResponse;
import gr.techpro.absence.entity.Absence;
import gr.techpro.absence.entity.Enrollment;
import gr.techpro.absence.entity.Session;
import gr.techpro.absence.enums.AbsenceStatus;

public class AbsenceMapper {

    public AbsenceResponse toResponse(Absence absence) {
        AbsenceResponse response = new AbsenceResponse();
        response.setId(absence.getId());
        response.setEnrollmentId(absence.getEnrollment() != null ? absence.getEnrollment().getId() : null);
        response.setSessionId(absence.getSession() != null ? absence.getSession().getId() : null);
        response.setStatus(absence.getStatus());
        response.setJustified(absence.getJustified());
        response.setJustification(absence.getJustification());
        response.setRecordedAt(absence.getRecordedAt());
        response.setUpdatedAt(absence.getUpdatedAt());
        return response;
    }

    public Absence toEntity(AbsenceRequest request, Enrollment enrollment, Session session) {
        Absence absence = new Absence();
        absence.setEnrollment(enrollment);
        absence.setSession(session);
        absence.setStatus(request.getStatus() != null ? request.getStatus() : AbsenceStatus.ABSENT);
        absence.setJustified(false);
        return absence;
    }
}

