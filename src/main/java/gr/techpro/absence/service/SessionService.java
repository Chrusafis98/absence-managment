package gr.techpro.absence.service;

import gr.techpro.absence.dto.request.SessionRequest;
import gr.techpro.absence.dto.response.SessionResponse;
import gr.techpro.absence.entity.Module;
import gr.techpro.absence.entity.Session;
import gr.techpro.absence.exception.ResourceNotFoundException;
import gr.techpro.absence.repository.ModuleRepository;
import gr.techpro.absence.repository.SessionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SessionService {

    private final SessionRepository sessionRepository;
    private final ModuleRepository moduleRepository;

    public SessionService(SessionRepository sessionRepository, ModuleRepository moduleRepository) {
        this.sessionRepository = sessionRepository;
        this.moduleRepository = moduleRepository;
    }

    public SessionResponse createSession(Long moduleId, SessionRequest request) {
        Module module = moduleRepository.findById(moduleId)
                .orElseThrow(() -> new ResourceNotFoundException("Module not found with id: " + moduleId));

        Session session = new Session();
        session.setModule(module);
        session.setSessionDate(request.getSessionDate());
        session.setStartTime(request.getStartTime());
        session.setEndTime(request.getEndTime());
        session.setSessionType(request.getSessionType());
        session.setTopic(request.getTopic());

        return SessionResponse.fromEntity(sessionRepository.save(session));
    }

    public List<SessionResponse> getSessionsByModule(Long moduleId, LocalDate from, LocalDate to) {
        List<Session> sessions;
        if (from != null && to != null) {
            sessions = sessionRepository.findByModuleIdAndSessionDateBetween(moduleId, from, to);
        } else {
            sessions = sessionRepository.findByModuleId(moduleId);
        }

        return sessions.stream()
                .map(SessionResponse::fromEntity)
                .collect(Collectors.toList());
    }
}
