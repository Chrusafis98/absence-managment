package gr.techpro.absence.entity;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "instructor", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"email"})
})
public class Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    @ManyToMany
    @JoinTable(
    name = "module_instructor",
    joinColumns = @JoinColumn(name = "instructor_id"),
    inverseJoinColumns = @JoinColumn(name = "module_id")
    )
    private List<Module> modules;


    // constructors
   
    public Instructor() {}

    public Instructor(String firstName, String lastName, String email) {
        
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
       
    }

    // getters
    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }


    // setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public void setId(Long id) {
        this.id = id;
    }
}
