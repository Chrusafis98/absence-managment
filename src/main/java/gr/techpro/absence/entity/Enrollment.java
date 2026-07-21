package gr.techpro.absence.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

import gr.techpro.absence.enums.EnrollmentStatus;

@Entity
@Table(name = "enrollment", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"module_id", "student_id"})
})
public class Enrollment {

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private EnrollmentStatus status;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "module_id")
    private Module module;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

    @Column(name = "enrolled_at", nullable = false)
    private LocalDate enrolledAt;

    // constructors
    public Enrollment() {
        this.enrolledAt = LocalDate.now();
        this.status = EnrollmentStatus.ACTIVE;
    }

    public Enrollment(Module module, Student student) {
        this.module = module;
        this.student = student;
        this.enrolledAt = LocalDate.now();
        this.status = EnrollmentStatus.ACTIVE;
    }

    // getters
    public Long getId() {
        return id;  
    }

    public Module getModule() {
        return module;
    }

    public Student getStudent() {
        return student;
    }

    public LocalDate getEnrolledAt() {
        return enrolledAt;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    // setters
    public void setId(Long id) {
        this.id = id;   
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setEnrolledAt(LocalDate enrolledAt) {
        this.enrolledAt = enrolledAt;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }
   
}
