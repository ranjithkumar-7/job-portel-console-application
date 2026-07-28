package service;

import dsa.BinarySearch;
import dsa.Comparer;
import dsa.LinearSearch;
import dsa.SelectionSort;
import model.Admin;
import model.Applicant;
import model.Company;
import model.Job;
import model.User;

import java.util.ArrayList;
import java.util.List;


public class AdminService {
    private final DataStore store = DataStore.getInstance();

    public User login(String email, String password) {
        Admin admin = store.getAdmin();
        if (admin != null && admin.getEmail().equals(email) && admin.getPassword().equals(password)) {
            store.getActiveSessions().put(email, admin);
            return admin;
        }
        return null;
    }

    public void logout(String email) {
        store.getActiveSessions().remove(email);
    }

    public List<Applicant> viewAllApplicants() { return store.getApplicants(); }
    public List<Company> viewAllCompanies() { return store.getCompanies(); }
    public List<Job> viewAllJobs() { return store.getJobs(); }

    public String deleteApplicant(String applicantId) {
        Applicant target = null;
        for (Applicant a : store.getApplicants()) {
            if (a.getId().equalsIgnoreCase(applicantId.trim())) { target = a; break; }
        }
        if (target == null) return "ERROR: Applicant not found.";
        store.getApplicants().remove(target);
        store.getEmailIndex().remove(target.getEmail());
        return "SUCCESS: Applicant " + target.getName() + " removed.";
    }

    public String deleteCompany(String companyId) {
        Company target = null;
        for (Company c : store.getCompanies()) {
            if (c.getId().equalsIgnoreCase(companyId.trim())) { target = c; break; }
        }
        if (target == null) return "ERROR: Company not found.";
        store.getCompanies().remove(target);
        store.getEmailIndex().remove(target.getEmail());

        
        final String targetCompanyId = target.getId();
        List<Job> toRemove = new ArrayList<>();
        for (Job job : store.getJobs()) {
            if (job.getCompanyId().equals(targetCompanyId)) toRemove.add(job);
        }
        for (Job job : toRemove) {
            store.getJobs().remove(job);
        }
        return "SUCCESS: Company " + target.getName() + " and its job postings removed.";
    }

    public String deleteJob(String jobId) {
        Job target = null;
        for (Job j : store.getJobs()) {
            if (j.getJobId().equalsIgnoreCase(jobId.trim())) { target = j; break; }
        }
        if (target == null) return "ERROR: Job not found.";
        store.getJobs().remove(target);
        return "SUCCESS: Job " + target.getTitle() + " removed.";
    }

    
    public List<Company> searchCompanyByName(String name) {
        return LinearSearch.search(store.getCompanies(), name, Company::getName);
    }

    
    public Applicant searchApplicantById(String applicantId) {
        return BinarySearch.search(store.getApplicants(), applicantId, Applicant::getId);
    }

    
    public List<Company> sortCompaniesByName(boolean ascending) {
        List<Company> companiesCopy = new ArrayList<>(store.getCompanies());
        Comparer<Company> comparer = ascending
                ? (a, b) -> a.getName().compareToIgnoreCase(b.getName())
                : (a, b) -> b.getName().compareToIgnoreCase(a.getName());
        SelectionSort.sort(companiesCopy, comparer);
        return companiesCopy;
    }

    public String getDashboardSummary() {
        int totalApplicants = store.getApplicants().size();
        int totalCompanies = store.getCompanies().size();
        int totalJobs = store.getJobs().size();
        int totalApplications = store.getApplications().size();

        int activeJobs = 0;
        for (Job job : store.getJobs()) {
            if (job.isActive()) activeJobs++;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("========== ADMIN DASHBOARD ==========\n");
        sb.append("Total Registered Applicants   : ").append(totalApplicants).append("\n");
        sb.append("Total Registered Companies    : ").append(totalCompanies).append("\n");
        sb.append("Total Jobs Posted             : ").append(totalJobs).append("\n");
        sb.append("Active Jobs                   : ").append(activeJobs).append("\n");
        sb.append("Total Applications Submitted  : ").append(totalApplications).append("\n");
        sb.append("Applications Pending Review   : ").append(store.getApplicationQueue().size()).append("\n");
        sb.append("======================================");
        return sb.toString();
    }
}
