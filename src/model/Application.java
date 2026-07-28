package model;


public class Application {
    private final String applicationId;
    private final String jobId;
    private final String applicantId;
    private final String applicantName;
    private final String jobTitle;
    private String status; 
    private final long appliedTimestamp;

    public Application(String applicationId, String jobId, String applicantId, String applicantName, String jobTitle) {
        this.applicationId = applicationId;
        this.jobId = jobId;
        this.applicantId = applicantId;
        this.applicantName = applicantName;
        this.jobTitle = jobTitle;
        this.status = "PENDING";
        this.appliedTimestamp = System.currentTimeMillis();
    }

    public String getApplicationId() { return applicationId; }
    public String getJobId() { return jobId; }
    public String getApplicantId() { return applicantId; }
    public String getApplicantName() { return applicantName; }
    public String getJobTitle() { return jobTitle; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public long getAppliedTimestamp() { return appliedTimestamp; }

    @Override
    public String toString() {
        return String.format("AppID: %s | Job: %s | Applicant: %s | Status: %s",
                applicationId, jobTitle, applicantName, status);
    }
}
