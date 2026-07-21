package gr.techpro.absence.repository;

import gr.techpro.absence.entity.Session;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SessionRepository extends JpaRepository<Session, Long> {

    List<Session> findByModuleId(Long moduleId);

    List<Session> findByModuleIdAndSessionDateBetween(Long moduleId, java.time.LocalDate from, java.time.LocalDate to);

    long countByModuleId(Long moduleId);
    
}
