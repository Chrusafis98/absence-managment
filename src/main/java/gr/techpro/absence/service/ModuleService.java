package gr.techpro.absence.service;

import gr.techpro.absence.dto.request.ModuleRequest;
import gr.techpro.absence.dto.response.ModuleResponse;
import gr.techpro.absence.entity.Instructor;
import gr.techpro.absence.entity.Module;
import gr.techpro.absence.entity.ModuleInstructor;
import gr.techpro.absence.entity.Session;
import gr.techpro.absence.enums.ModuleInstructorRole;
import gr.techpro.absence.exception.ResourceNotFoundException;
import gr.techpro.absence.mappers.ModuleMapper;
import gr.techpro.absence.repository.InstructorRepository;
import gr.techpro.absence.repository.ModuleInstructorRepository;
import gr.techpro.absence.repository.ModuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleService {

    private final ModuleRepository moduleRepository;
    private final ModuleInstructorRepository moduleInstructorRepository;
    private final InstructorRepository instructorRepository;
    private final ModuleMapper moduleMapper;

    public ModuleService(ModuleRepository moduleRepository, ModuleInstructorRepository moduleInstructorRepository,
                         InstructorRepository instructorRepository) {
        this.moduleRepository = moduleRepository;
        this.moduleInstructorRepository = moduleInstructorRepository;
        this.instructorRepository = instructorRepository;
        this.moduleMapper = new ModuleMapper();
    }

    public Module getOrThrow(Long id) {
        return moduleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + id));
    }

    public ModuleResponse getModule(Long id) {
        return moduleMapper.toResponse(getOrThrow(id));
    }

    public List<ModuleResponse> getAllModules() {
        return moduleRepository.findAll().stream()
                .map(moduleMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ModuleResponse createModule(ModuleRequest request) {
        Module module = moduleMapper.toEntity(request);
        return moduleMapper.toResponse(moduleRepository.save(module));
    }

    public ModuleResponse updateModule(Long id, ModuleRequest request) {
        Module existing = getOrThrow(id);
        existing.setTitle(request.getTitle());
        existing.setCode(request.getCode());
        existing.setCredits(request.getCredits());
        existing.setSemester(request.getSemester());
        existing.setAcademicYear(request.getAcademicYear());
        return moduleMapper.toResponse(moduleRepository.save(existing));
    }

    public void deleteModule(Long id) {
        moduleRepository.delete(getOrThrow(id));
    }

    public void assignInstructorToModule(Long moduleId, Long instructorId, ModuleInstructorRole role) {
        Module module = getOrThrow(moduleId);
        Instructor instructor = instructorRepository.findById(instructorId)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + instructorId));

        boolean alreadyAssigned = moduleInstructorRepository.existsByModuleIdAndInstructorId(moduleId, instructorId);

        if (alreadyAssigned) {
            throw new IllegalArgumentException("Instructor is already assigned to this module.");
        }

        ModuleInstructor moduleInstructor = new ModuleInstructor();
        moduleInstructor.setModule(module);
        moduleInstructor.setInstructor(instructor);
        moduleInstructor.setRole(role != null ? role : ModuleInstructorRole.LEAD);

        moduleInstructorRepository.save(moduleInstructor);
    }

    
    public List<ModuleResponse> getSessionsByModule(Long moduleId, String from, String to) {
        Module module = getOrThrow(moduleId);
        return module.getSessions().stream()
                .filter(session -> !session.getSessionDate().isBefore(java.time.LocalDate.parse(from)) &&
                        !session.getSessionDate().isAfter(java.time.LocalDate.parse(to)))
                .map(session -> {
                    ModuleResponse response = moduleMapper.toResponse(module);
                    response.setSessionDate(session, session.getSessionDate());
                    return response;
                })
                .collect(Collectors.toList());
    }

    public void addSessionToModule(Long moduleId, String sessionDate) {
        Module module = getOrThrow(moduleId);
        Session session = new Session();
        session.setSessionDate(java.time.LocalDate.parse(sessionDate));
        module.addSession(session);
        moduleRepository.save(module);
    }

    
}
