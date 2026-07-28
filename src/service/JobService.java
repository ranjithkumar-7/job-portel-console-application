package service;

import dsa.BinarySearch;
import dsa.BubbleSort;
import dsa.Comparer;
import dsa.LinearSearch;
import dsa.MergeSort;
import dsa.QuickSort;
import model.Company;
import model.Job;
import utils.IdGenerator;
import utils.Validator;

import java.util.ArrayList;
import java.util.List;


public class JobService {
    private final DataStore store = DataStore.getInstance();

    public String postJob(Company company, String title, double salary, int experience, String description, String location) {
        if (!Validator.isNotEmpty(title)) return "ERROR: Job title cannot be empty.";
        if (salary < 0) return "ERROR: Salary cannot be negative.";
        if (experience < 0) return "ERROR: Experience cannot be negative.";

        String jobId = IdGenerator.nextJobId();
        Job job = new Job(jobId, title, company.getId(), company.getName(), salary, experience, description, location);
        store.getJobs().add(job);
        company.addPostedJob(jobId);
        return "SUCCESS: Job posted successfully with ID " + jobId;
    }

    public String updateJob(Company company, String jobId, String title, Double salary, Integer experience,
                             String description, String location) {
        Job job = findJobByIdExact(jobId);
        if (job == null) return "ERROR: Job not found.";
        if (!job.getCompanyId().equals(company.getId())) return "ERROR: You do not own this job posting.";

        if (Validator.isNotEmpty(title)) job.setTitle(title);
        if (salary != null && salary >= 0) job.setSalary(salary);
        if (experience != null && experience >= 0) job.setExperienceRequired(experience);
        if (Validator.isNotEmpty(description)) job.setDescription(description);
        if (Validator.isNotEmpty(location)) job.setLocation(location);
        return "SUCCESS: Job updated successfully.";
    }

    public String deleteJob(Company company, String jobId) {
        Job job = findJobByIdExact(jobId);
        if (job == null) return "ERROR: Job not found.";
        if (!job.getCompanyId().equals(company.getId())) return "ERROR: You do not own this job posting.";
        store.getJobs().remove(job);
        company.removePostedJob(jobId);
        return "SUCCESS: Job deleted successfully.";
    }

    
    public Job findJobByIdExact(String jobId) {
        if (jobId == null) return null;
        for (Job job : store.getJobs()) {
            if (job.getJobId().equalsIgnoreCase(jobId.trim())) return job;
        }
        return null;
    }

    
    public Job findJobById(String jobId) {
        return BinarySearch.search(store.getJobs(), jobId, Job::getJobId);
    }

    public List<Job> getAllJobs() { return store.getJobs(); }

    
    public List<Job> searchJobsByTitle(String title) {
        return LinearSearch.search(store.getJobs(), title, Job::getTitle);
    }

    
    public List<Job> sortJobsBySalary(boolean ascending) {
        List<Job> jobsCopy = new ArrayList<>(store.getJobs());
        Comparer<Job> comparer = ascending
                ? (a, b) -> Double.compare(a.getSalary(), b.getSalary())
                : (a, b) -> Double.compare(b.getSalary(), a.getSalary());
        BubbleSort.sort(jobsCopy, comparer);
        return jobsCopy;
    }

    
    public List<Job> sortJobsByExperience(boolean ascending) {
        List<Job> jobsCopy = new ArrayList<>(store.getJobs());
        Comparer<Job> comparer = ascending
                ? (a, b) -> Integer.compare(a.getExperienceRequired(), b.getExperienceRequired())
                : (a, b) -> Integer.compare(b.getExperienceRequired(), a.getExperienceRequired());
        MergeSort.sort(jobsCopy, comparer);
        return jobsCopy;
    }

    
    public List<Job> sortJobsAlphabetically(boolean ascending) {
        List<Job> jobsCopy = new ArrayList<>(store.getJobs());
        Comparer<Job> comparer = ascending
                ? (a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle())
                : (a, b) -> b.getTitle().compareToIgnoreCase(a.getTitle());
        QuickSort.sort(jobsCopy, comparer);
        return jobsCopy;
    }

    
    public void recordView(Job job) {
        store.pushRecentlyViewed(job);
    }

    
    public List<Job> getRecentlyViewedJobs() {
        List<Job> source = new ArrayList<>(store.getRecentlyViewedJobs());
        List<Job> reversed = new ArrayList<>();
        for (int i = source.size() - 1; i >= 0; i--) {
            reversed.add(source.get(i));
        }
        return reversed;
    }
}
