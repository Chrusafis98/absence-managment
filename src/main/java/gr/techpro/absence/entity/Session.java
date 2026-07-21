package gr.techpro.absence.entity;

import gr.techpro.absence.enums.SessionType;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "session", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"module_id", "session_date", "start_time", "end_time"})
})
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "module_id")
    private Module module;

    @Column(name = "session_date", nullable = false)
    private LocalDate sessionDate;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "session_type", nullable = false)
    private SessionType sessionType;

    private String topic;

    // constructors
    public Session() {
    }

    public Session(Module module, LocalDate sessionDate, LocalTime startTime, LocalTime endTime) {
        this.module = module;
        this.sessionDate = sessionDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.sessionType = SessionType.LECTURE; // default session type
    }

    // getters
    public Long getId() {
        return id;  
    }

    public Module getModule() {
        return module;
    }

    public LocalDate getSessionDate() {
        return sessionDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public SessionType getSessionType() {
        return sessionType;
    }

    public String getTopic() {
        return topic;
    }

    //setters
    public void setModule(Module module) {
        this.module = module;
    }

    public void setSessionDate(LocalDate sessionDate) {
        this.sessionDate = sessionDate;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public void setSessionType(SessionType sessionType) {
        this.sessionType = sessionType;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

}
