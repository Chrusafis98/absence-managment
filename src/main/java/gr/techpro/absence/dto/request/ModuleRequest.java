package gr.techpro.absence.dto.request;

import gr.techpro.absence.enums.Semester;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ModuleRequest {

    @NotBlank(message = "Module code is required")
    private String code;

    @NotBlank(message = "Module title is required")
    private String title;

    @NotNull(message = "Credits are required")
    private Integer credits;

    @NotNull(message = "Semester is required")
    private Semester semester;

    @NotNull(message = "Academic year is required")
    @Min(value = 2000, message = "Academic year must be at least 2000")
    private Integer academicYear;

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
}
