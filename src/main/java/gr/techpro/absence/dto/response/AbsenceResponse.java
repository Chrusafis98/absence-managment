package gr.techpro.absence.dto.response;

import java.time.LocalDateTime;

import gr.techpro.absence.enums.AbsenceStatus;

public class AbsenceResponse {

    private Long id;
    private Long enrollmentId;
    private Long sessionId;
    private Boolean justified;
    private String justification;
    private AbsenceStatus status;
    private LocalDateTime recordedAt;
    private LocalDateTime updatedAt;


    // Getters
    public Long getId() {
        return id;
    }

    public Long getEnrollmentId() {
        return enrollmentId;
    }

    public Long getSessionId() {
        return sessionId;
    }

    public AbsenceStatus getStatus() {
        return status;
    }

    public Boolean getJustified() {
        return justified;
    }

    public String getJustification() {
        return justification;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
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

    public void setJustified(Boolean justified) {
        this.justified = justified;
    }

    public void setJustification(String justification) {
        this.justification = justification;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

}
