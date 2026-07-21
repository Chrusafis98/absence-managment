package gr.techpro.absence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import gr.techpro.absence.enums.AbsenceStatus;

@Entity
@Table(name = "absence", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"enrollment_id", "session_id"})
})
public class Absence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "enrollment_id")
    private Enrollment enrollment;

    @ManyToOne
    @JoinColumn(name = "session_id")
    private Session session;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private AbsenceStatus status;

    @Transient
    private LocalDateTime createdAt;
    
    @Column(name = "recorded_at", nullable = false)
    private LocalDateTime recordedAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @Column(name = "justification")
    private String justification;

    @Column(name = "justified", nullable = false)
    private Boolean justified;

    

    //constructors
    public Absence() {
        this.status = AbsenceStatus.ABSENT;
        this.recordedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.justified = false;
    }

    public Absence(Enrollment enrollment, String reason) {
        this.enrollment = enrollment;
        this.status = AbsenceStatus.ABSENT;
        this.recordedAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.justified = false;
        this.justification = reason;
    }

    // getters
    public Long getId() {
        return id;
    }

    public Enrollment getEnrollment() {
        return enrollment;
    }

    public Session getSession() {
        return session;
    }

    public AbsenceStatus getStatus() {
        return status;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getJustification() {
        return justification;
    }

    public Boolean getJustified() {
        return justified;
    }

    // setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setEnrollment(Enrollment enrollment) {
        this.enrollment = enrollment;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public void setStatus(AbsenceStatus status) {
        this.status = status;
    }
    
    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public void setJustification(String justification) {
        this.justification = justification;
    }

    public void setJustified(Boolean justified) {
        this.justified = justified;
    }

}
