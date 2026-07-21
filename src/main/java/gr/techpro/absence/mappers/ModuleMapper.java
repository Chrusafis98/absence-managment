package gr.techpro.absence.mappers;

import gr.techpro.absence.dto.request.ModuleRequest;
import gr.techpro.absence.dto.response.ModuleResponse;
import gr.techpro.absence.entity.Module;

public class ModuleMapper {

    public ModuleResponse toResponse(Module module) {
        if (module == null) {
            return null;
        }

        ModuleResponse response = new ModuleResponse();
        response.setId(module.getId());
        response.setCode(module.getCode());
        response.setTitle(module.getTitle());
        response.setCredits(module.getCredits());
        response.setSemester(module.getSemester());
        response.setAcademicYear(module.getAcademicYear());
        response.setCreatedAt(module.getCreatedAt());
        return response;
    }

    public Module toEntity(ModuleRequest request) {
        if (request == null) {
            return null;
        }

        Module module = new Module();
        module.setCode(request.getCode());
        module.setTitle(request.getTitle());
        module.setCredits(request.getCredits());
        module.setSemester(request.getSemester());
        module.setAcademicYear(request.getAcademicYear());
        return module;
    }
}
