package gr.techpro.absence.mappers;

import gr.techpro.absence.dto.request.StudentRequest;
import gr.techpro.absence.dto.response.StudentResponse;
import gr.techpro.absence.entity.Student;

public class StudentMapper {

    public StudentResponse toResponse(Student student) {
        if (student == null) {
            return null;
        }

        StudentResponse response = new StudentResponse();
        response.setId(student.getId());
        response.setFirstName(student.getFirstName());
        response.setLastName(student.getLastName());
        response.setEmail(student.getEmail());
        response.setStudentNumber(student.getStudentNumber());
        response.setEnrollmentDate(student.getEnrollmentDate());
        response.setCreatedAt(student.getCreatedAt());
        return response;
    }

    public Student toEntity(StudentRequest request) {
        if (request == null) {
            return null;
        }

        Student student = new Student();
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setEmail(request.getEmail());
        student.setStudentNumber(request.getStudentNumber());
        student.setEnrollmentDate(request.getEnrollmentDate());
        return student;
    }
}
