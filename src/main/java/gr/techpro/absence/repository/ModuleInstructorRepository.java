package gr.techpro.absence.repository;

import gr.techpro.absence.entity.ModuleInstructor;



import org.springframework.data.jpa.repository.JpaRepository;

public interface ModuleInstructorRepository extends JpaRepository<ModuleInstructor, Long> {

    boolean existsByModuleIdAndInstructorId(Long moduleId, Long instructorId);
}
