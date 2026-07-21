package gr.techpro.absence.service;

import gr.techpro.absence.dto.request.InstructorRequest;
import gr.techpro.absence.dto.response.InstructorResponse;
import gr.techpro.absence.entity.Instructor;
import gr.techpro.absence.exception.ResourceNotFoundException;
import gr.techpro.absence.repository.InstructorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public Instructor getOrThrow(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id));
    }

    public InstructorResponse createInstructor(InstructorRequest request) {
        Instructor instructor = new Instructor();
        instructor.setFirstName(request.getFirstName());
        instructor.setLastName(request.getLastName());
        instructor.setEmail(request.getEmail());
        return InstructorResponse.fromEntity(instructorRepository.save(instructor));
    }

    public InstructorResponse getInstructorById(Long id) {
        return InstructorResponse.fromEntity(getOrThrow(id));
    }

    public InstructorResponse updateInstructor(Long id, InstructorRequest request) {
        Instructor existingInstructor = getOrThrow(id);
        existingInstructor.setFirstName(request.getFirstName());
        existingInstructor.setLastName(request.getLastName());
        existingInstructor.setEmail(request.getEmail());
        return InstructorResponse.fromEntity(instructorRepository.save(existingInstructor));
    }

    public void deleteInstructor(Long id) {
        instructorRepository.delete(getOrThrow(id));
    }

    public List<InstructorResponse> getAllInstructors() {
        return instructorRepository.findAll().stream()
                .map(InstructorResponse::fromEntity)
                .collect(Collectors.toList());
    }

    public List<InstructorResponse> getInstructorsByModule(Long moduleId) {
        return instructorRepository.findByModules_Id(moduleId).stream()
                .map(InstructorResponse::fromEntity)
                .collect(Collectors.toList());
    }
}
