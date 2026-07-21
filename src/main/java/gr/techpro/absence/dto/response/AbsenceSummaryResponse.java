package gr.techpro.absence.dto.response;

import lombok.Data;

@Data
public class AbsenceSummaryResponse {

    private Long studentId;
    private Long moduleId;
    private long totalSessions;
    private long attended;
    private long absent;
    private long justifiedAbsences;
    private double absenceRate;

    public AbsenceSummaryResponse(
            Long studentId,
            Long moduleId,
            long totalSessions,
            long attended,
            long absent,
            long justifiedAbsences,
            double absenceRate
    ){
        this.studentId = studentId;
        this.moduleId = moduleId;
        this.totalSessions = totalSessions;
        this.attended = attended;
        this.absent = absent;
        this.justifiedAbsences = justifiedAbsences;
        this.absenceRate = absenceRate;
    } 

}
