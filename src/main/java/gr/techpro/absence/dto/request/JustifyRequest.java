package gr.techpro.absence.dto.request;

import jakarta.validation.constraints.NotNull;

public class JustifyRequest {

    @NotNull(message = "Justified status is required")
    private Boolean justified;

    private String justification;

    public Boolean getJustified() {
        return justified;
    }

    public String getJustification() {
        return justification;
    }

    public void setJustified(Boolean justified) {
        this.justified = justified;
    }

    public void setJustification(String justification) {
        this.justification = justification;
    }

}
