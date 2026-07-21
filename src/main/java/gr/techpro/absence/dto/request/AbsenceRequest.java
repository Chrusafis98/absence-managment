package gr.techpro.absence.dto.request;

import gr.techpro.absence.enums.AbsenceStatus;
import jakarta.validation.constraints.NotNull;

public class AbsenceRequest {

    @NotNull(message = "Enrollment ID cannot be null")
    private Long enrollmentId;

    @NotNull(message = "Session ID cannot be null")
    private Long sessionId;

    @NotNull(message = "Status is required")
    private AbsenceStatus status;

    public Long getEnrollmentId() {
        return enrollmentId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public AbsenceStatus getStatus() {
        return status;
    }

    public void setEnrollmentId(Long enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public void setStatus(AbsenceStatus status) {
        this.status = status;
    }

}
