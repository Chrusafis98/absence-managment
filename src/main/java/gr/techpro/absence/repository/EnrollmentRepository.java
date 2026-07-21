package gr.techpro.absence.repository;

import gr.techpro.absence.entity.Enrollment;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentIdAndModuleId(Long studentId, Long moduleId);

    Optional<Enrollment> findByStudentIdAndModuleId(Long studentId, Long moduleId);

    List<Enrollment> findEnrollmentsByModuleId(Long moduleId);


}
