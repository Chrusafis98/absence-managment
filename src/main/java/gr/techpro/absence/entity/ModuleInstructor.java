package gr.techpro.absence.entity;

import gr.techpro.absence.enums.ModuleInstructorRole;
import jakarta.persistence.*;


@Entity
@Table(name = "module_instructor", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"module_id", "instructor_id"})
})
public class ModuleInstructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_id")
    private Module module;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;

    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false)
    private ModuleInstructorRole role;

    public ModuleInstructor() {
    }

    public ModuleInstructor(Module module, Instructor instructor, ModuleInstructorRole role) {
        this.module = module;
        this.instructor = instructor;
        this.role = role;
    }

    // getters
    public Long getId() {
        return id;
    }

    public Module getModule() {
        return module;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public ModuleInstructorRole getRole() {
        return role;
    }

    // setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setModule(Module module) {
        this.module = module;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public void setRole(ModuleInstructorRole role) {
        this.role = role;
    }
}
