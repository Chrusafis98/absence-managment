package gr.techpro.absence.dto.response;

import gr.techpro.absence.entity.Instructor;

public class InstructorResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    public InstructorResponse() {
    }

    public InstructorResponse(Long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public static InstructorResponse fromEntity(Instructor instructor) {
        if (instructor == null) {
            return null;
        }

        return new InstructorResponse(
                instructor.getId(),
                instructor.getFirstName(),
                instructor.getLastName(),
                instructor.getEmail()
        );
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
