package gr.techpro.absence.mappers;

import gr.techpro.absence.dto.request.EnrollmentRequest;
import gr.techpro.absence.dto.response.EnrollmentResponse;
import gr.techpro.absence.entity.Enrollment;
import gr.techpro.absence.entity.Module;
import gr.techpro.absence.entity.Student;

public class EnrollmentMapper {

    public EnrollmentResponse toResponse(Enrollment enrollment) {
        EnrollmentResponse response = new EnrollmentResponse();
        response.setId(enrollment.getId());
        response.setStudentId(enrollment.getStudent() != null ? enrollment.getStudent().getId() : null);
        response.setStudentName(enrollment.getStudent() != null
                ? enrollment.getStudent().getFirstName() + " " + enrollment.getStudent().getLastName()
                : null);
        response.setModuleId(enrollment.getModule() != null ? enrollment.getModule().getId() : null);
        response.setModuleName(enrollment.getModule() != null ? enrollment.getModule().getTitle() : null);
        response.setEnrollmentAt(enrollment.getEnrolledAt());
        response.setStatus(enrollment.getStatus() != null ? enrollment.getStatus().name() : null);
        return response;
    }

    public Enrollment toEntity(EnrollmentRequest request, Student student, Module module) {
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setModule(module);
        return enrollment;
    }
}

