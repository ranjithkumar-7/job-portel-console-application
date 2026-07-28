package model;


public class Job {
    private final String jobId;
    private String title;
    private final String companyId;
    private final String companyName;
    private double salary;
    private int experienceRequired; 
    private String description;
    private String location;
    private boolean active;

    public Job(String jobId, String title, String companyId, String companyName,
               double salary, int experienceRequired, String description, String location) {
        this.jobId = jobId;
        this.title = title;
        this.companyId = companyId;
        this.companyName = companyName;
        this.salary = salary;
        this.experienceRequired = experienceRequired;
        this.description = description;
        this.location = location;
        this.active = true;
    }

    public String getJobId() { return jobId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCompanyId() { return companyId; }
    public String getCompanyName() { return companyName; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public int getExperienceRequired() { return experienceRequired; }
    public void setExperienceRequired(int experienceRequired) { this.experienceRequired = experienceRequired; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    @Override
    public String toString() {
        return String.format("[%s] %s | Company: %s | Location: %s | Salary: %.2f | Exp: %d yrs",
                jobId, title, companyName, location, salary, experienceRequired);
    }
}
