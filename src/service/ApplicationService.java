package service;

import model.Applicant;
import model.Application;
import model.Job;
import utils.IdGenerator;

import java.util.ArrayList;
import java.util.List;


public class ApplicationService {
    private final DataStore store = DataStore.getInstance();

    public String applyForJob(Applicant applicant, Job job) {
        if (job == null) return "ERROR: Job not found.";
        if (!job.isActive()) return "ERROR: This job is no longer active.";
        if (applicant.hasApplied(job.getJobId())) return "ERROR: You have already applied for this job.";

        String appId = IdGenerator.nextApplicationId();
        Application application = new Application(appId, job.getJobId(), applicant.getId(), applicant.getName(), job.getTitle());
        store.getApplications().add(application);
        store.getApplicationQueue().offer(application); 
        applicant.addAppliedJob(job.getJobId());
        return "SUCCESS: Application submitted successfully! Application ID: " + appId;
    }

    
    public Application processNextApplication() {
        return store.getApplicationQueue().poll();
    }

    public List<Application> getApplicationsByApplicant(Applicant applicant) {
        List<Application> result = new ArrayList<>();
        for (Application app : store.getApplications()) {
            if (app.getApplicantId().equals(applicant.getId())) result.add(app);
        }
        return result;
    }

    public List<Application> getApplicationsByJob(String jobId) {
        List<Application> result = new ArrayList<>();
        for (Application app : store.getApplications()) {
            if (app.getJobId().equalsIgnoreCase(jobId.trim())) result.add(app);
        }
        return result;
    }

    public List<Application> getAllApplications() { return store.getApplications(); }
}
