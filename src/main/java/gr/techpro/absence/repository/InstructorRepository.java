package gr.techpro.absence.repository;

import gr.techpro.absence.entity.Instructor;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {

    List<Instructor> findByModules_Id(Long moduleId);
}
