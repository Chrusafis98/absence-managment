package gr.techpro.absence.service;

import gr.techpro.absence.dto.request.EnrollmentRequest;
import gr.techpro.absence.dto.response.EnrollmentResponse;
import gr.techpro.absence.entity.Enrollment;
import gr.techpro.absence.entity.Module;
import gr.techpro.absence.entity.Student;
import gr.techpro.absence.exception.DuplicateEnrollmentException;
import gr.techpro.absence.exception.ResourceNotFoundException;
import gr.techpro.absence.mappers.EnrollmentMapper;
import gr.techpro.absence.repository.EnrollmentRepository;
import gr.techpro.absence.repository.ModuleRepository;
import gr.techpro.absence.repository.StudentRepository;

import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final ModuleRepository moduleRepository;
    private final EnrollmentMapper enrollmentMapper;

    public EnrollmentService(EnrollmentRepository enrollmentRepository, StudentRepository studentRepository, ModuleRepository moduleRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.moduleRepository = moduleRepository;
        this.enrollmentMapper = new EnrollmentMapper();
    }

    public EnrollmentResponse enrollStudent(EnrollmentRequest request) {
        if (enrollmentRepository.existsByStudentIdAndModuleId(request.getStudentId(), request.getModuleId())) {
            throw new DuplicateEnrollmentException("Student is already enrolled in this module.");
        }

        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + request.getStudentId()));
        Module module = moduleRepository.findById(request.getModuleId())
                .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + request.getModuleId()));

        Enrollment enrollment = enrollmentMapper.toEntity(request, student, module);
        return enrollmentMapper.toResponse(enrollmentRepository.save(enrollment));
    }

    public EnrollmentResponse getEnrollment(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found with id: " + id));
        return enrollmentMapper.toResponse(enrollment);
    }

    public void deleteEnrollment(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found with id: " + id));
        enrollmentRepository.delete(enrollment);
    }
}


