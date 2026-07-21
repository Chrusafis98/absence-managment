package gr.techpro.absence.dto.response;

public class AtRiskStudentResponse {

    private Long studentId;
    private String studentName;
    private String lastName;
    private String studentNumber;
    private double absenceRate;

    public AtRiskStudentResponse(){

    }

    public AtRiskStudentResponse(Long studentId, String firstName, String lastName, String studentNumber, double absenceRate) {
        this.studentId = studentId;
        this.studentName = firstName;
        this.lastName = lastName;
        this.studentNumber = studentNumber;
        this.absenceRate = absenceRate;
    }

    public Long getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public double getAbsenceRate() {
        return absenceRate;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public void setAbsenceRate(double absenceRate) {
        this.absenceRate = absenceRate;
    }

}
