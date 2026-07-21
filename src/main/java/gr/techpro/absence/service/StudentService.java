package gr.techpro.absence.service;

import gr.techpro.absence.dto.request.StudentRequest;
import gr.techpro.absence.dto.response.StudentResponse;
import gr.techpro.absence.entity.Student;
import gr.techpro.absence.exception.ResourceNotFoundException;
import gr.techpro.absence.mappers.StudentMapper;
import gr.techpro.absence.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        this.studentMapper = new StudentMapper();
    }

    public Student getOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with id: " + id));
    }

    public StudentResponse getStudent(Long id) {
        return studentMapper.toResponse(getOrThrow(id));
    }

    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(studentMapper::toResponse)
                .collect(Collectors.toList());
    }

    public StudentResponse createStudent(StudentRequest request) {
        Student student = studentMapper.toEntity(request);
        return studentMapper.toResponse(studentRepository.save(student));
    }

    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student existing = getOrThrow(id);
        existing.setFirstName(request.getFirstName());
        existing.setLastName(request.getLastName());
        existing.setEmail(request.getEmail());
        existing.setStudentNumber(request.getStudentNumber());
        existing.setEnrollmentDate(request.getEnrollmentDate());
        return studentMapper.toResponse(studentRepository.save(existing));
    }

    public void deleteStudent(Long id) {
        studentRepository.delete(getOrThrow(id));
    }
}

