package gr.techpro.absence.dto.response;

import gr.techpro.absence.entity.Module;
import gr.techpro.absence.entity.Session;
import gr.techpro.absence.enums.Semester;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ModuleResponse {

    private Long id;
    private String code;
    private String title;
    private Integer credits;
    private Semester semester;
    private Integer academicYear;
    private LocalDateTime createdAt;

    public ModuleResponse() {
    }

    public ModuleResponse(Long id, String code, String title, Integer credits,
                          Semester semester, Integer academicYear, LocalDateTime createdAt) {
        this.id = id;
        this.code = code;
        this.title = title;
        this.credits = credits;
        this.semester = semester;
        this.academicYear = academicYear;
        this.createdAt = createdAt;
    }

    public static ModuleResponse fromEntity(Module module) {
        if (module == null) {
            return null;
        }

        return new ModuleResponse(
                module.getId(),
                module.getCode(),
                module.getTitle(),
                module.getCredits(),
                module.getSemester(),
                module.getAcademicYear(),
                module.getCreatedAt()
        );
    }
    

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getCredits() {
        return credits;
    }

    public void setCredits(Integer credits) {
        this.credits = credits;
    }

    public Semester getSemester() {
        return semester;
    }

    public void setSemester(Semester semester) {
        this.semester = semester;
    }

    public Integer getAcademicYear() {
        return academicYear;
    }

    public void setAcademicYear(Integer academicYear) {
        this.academicYear = academicYear;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate setSessionDate(Session session, LocalDate date) {
        if (session != null) {
            session.setSessionDate(date);
        }
        return date;
    }
}
