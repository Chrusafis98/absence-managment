package gr.techpro.absence.entity;

import gr.techpro.absence.enums.Semester;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Entity
@Table(name = "module", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"code", "academic_year", "semester"})
})
public class Module {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "credits", nullable = false)
    private int credits;

    @Enumerated(EnumType.STRING)
    @Column(name = "semester", nullable = false)
    private Semester semester;

    @Column(name = "academic_year", nullable = false)
    private int academicYear;

    @ManyToMany(mappedBy = "modules")
    private List<Instructor> instructors;

    // constructors
    public Module() {
        this.createdAt = LocalDateTime.now();
    }

    public Module(String code, String title, int credits, Semester semester, int academicYear) {
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.semester = semester;
        this.academicYear = academicYear;
        this.createdAt = LocalDateTime.now();
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public int getCredits() {
        return credits;
    }

    public Semester getSemester() {
        return semester;
    }

    public int getAcademicYear() {
        return academicYear;
    }

    

    // setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public void setSemester(Semester semester) {
        this.semester = semester;
    }

    public void setAcademicYear(int academicYear) {
        this.academicYear = academicYear;
    }

    public List<Instructor> getInstructors() {

        return instructors;
        
    }

    public void addSession(Session session) {
        if (session != null) {
            session.setModule(this);
        }
    }

    public List<Session> getSessions() {
        return Optional.ofNullable(getSessions()).orElse(List.of());
    } 

    public LocalDate getSessionDate(Session session) {
        return session != null ? session.getSessionDate() : null;
    }

    public LocalDate getSessionDate() {
        List<Session> sessions = getSessions();
        return sessions.isEmpty() ? null : sessions.get(0).getSessionDate();
    }

    public LocalDate setSessionDate(Session session, LocalDate date) {
        if (session != null) {
            session.setSessionDate(date);
        }
        return date;
    }

    



}
