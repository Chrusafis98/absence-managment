package gr.techpro.absence.dto.response;

import java.time.LocalDate;

public class EnrollmentResponse {

    private Long id;

    private Long studentId;
    private String studentName;

    private Long moduleId;
    private String moduleName;

    private LocalDate enrollmentAt;

    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Long getModuleId() {
        return moduleId;
    }

    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public LocalDate getEnrollmentAt() {
        return enrollmentAt;
    }

    public void setEnrollmentAt(LocalDate enrollmentAt) {
        this.enrollmentAt = enrollmentAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    
}
