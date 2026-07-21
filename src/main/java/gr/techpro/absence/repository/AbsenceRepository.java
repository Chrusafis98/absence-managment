package gr.techpro.absence.repository;

import gr.techpro.absence.entity.Absence;
import gr.techpro.absence.enums.AbsenceStatus;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AbsenceRepository extends JpaRepository<Absence, Long> {

    boolean existsByEnrollmentAndSession(gr.techpro.absence.entity.Enrollment enrollment, gr.techpro.absence.entity.Session session);

    List<Absence> findByEnrollmentModuleId(Long moduleId);

    List<Absence> findBySessionId(Long sessionId);

    List<Absence> findByEnrollmentStudentId(Long studentId);

    List<Absence> findByEnrollmentStudentIdAndEnrollmentModuleId(Long studentId, Long moduleId);

    long countByEnrollmentModuleIdAndStatus(Long enrollmentId, AbsenceStatus status);
}
