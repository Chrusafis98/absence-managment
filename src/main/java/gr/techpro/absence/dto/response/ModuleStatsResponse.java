package gr.techpro.absence.dto.response;

public class ModuleStatsResponse {

    private Long moduleId;
    private String moduleCode;
    private String moduleTitle;

    private Long worstSessionId;
    private String worstSessionTopic;
    private double highestAbsenceRate;

    private Long topStudentId;
    private String topStudentName;
    private long totalAbsences;

        public ModuleStatsResponse() {
        }

        public ModuleStatsResponse(Long moduleId, String moduleCode, String moduleTitle,
                                Long worstSessionId, String worstSessionTopic, double highestAbsenceRate,
                                Long topStudentId, String topStudentName, long totalAbsences){
            this.moduleId = moduleId;
            this.moduleCode = moduleCode;
            this.moduleTitle = moduleTitle;
            this.worstSessionId = worstSessionId;
            this.worstSessionTopic = worstSessionTopic;
            this.highestAbsenceRate = highestAbsenceRate;
            this.topStudentId = topStudentId;
            this.topStudentName = topStudentName;
            this.totalAbsences = totalAbsences;
    }                     

    //getters
    public Long getModuleId() {
        return moduleId;
    }

    public String getModuleCode() {
        return moduleCode;
    }

    public String getModuleTitle() {
        return moduleTitle;
    }

    public Long getWorstSessionId() {
        return worstSessionId;
    }

    public String getWorstSessionTopic() {
        return worstSessionTopic;
    }

    public double getHighestAbsenceRate() {
        return highestAbsenceRate;
    }

    public long getTopStudentId() {
        return topStudentId;
    }

    public String getTopStudentName() {
        return topStudentName;
    }

    public long getTotalAbsences() {
        return totalAbsences;
    }

    //setters
    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }

    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }

    public void setModuleTitle(String moduleTitle) {
        this.moduleTitle = moduleTitle;
    }

    public void setWorstSessionId(Long worstSessionId) {
        this.worstSessionId = worstSessionId;
    }

    public void setWorstSessionTopic(String worstSessionTopic) {
        this.worstSessionTopic = worstSessionTopic;
    }

    public void setHighestAbsenceRate(double highestAbsenceRate) {
        this.highestAbsenceRate = highestAbsenceRate;
    }

    public void setTopStudentId(long topStudentId) {
        this.topStudentId = topStudentId;
    }

    public void setTopStudentName(String topStudentName) {
        this.topStudentName = topStudentName;
    }

    public void setTotalAbsences(long totalAbsences) {
        this.totalAbsences = totalAbsences;
    }


    
}
