package gr.techpro.absence.mappers;

import gr.techpro.absence.dto.request.SessionRequest;
import gr.techpro.absence.dto.response.SessionResponse;
import gr.techpro.absence.entity.Module;
import gr.techpro.absence.entity.Session;

public class SessionMapper {

    public SessionResponse toResponse(Session session) {
        return SessionResponse.fromEntity(session);
    }

    public Session toEntity(SessionRequest request, Module module) {
        if (request == null) {
            return null;
        }

        Session session = new Session();
        session.setModule(module);
        return session;
    }
}
