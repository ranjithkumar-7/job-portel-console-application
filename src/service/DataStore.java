package service;

import model.Admin;
import model.Applicant;
import model.Application;
import model.Company;
import model.Job;
import model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;


public class DataStore {
    private static DataStore instance;

    private final List<Applicant> applicants;
    private final List<Company> companies;
    private final List<Job> jobs;
    private final List<Application> applications;

    private final Map<String, User> emailIndex;      
    private final Map<String, User> activeSessions;  

    private final Stack<Job> recentlyViewedJobs;
    private final Queue<Application> applicationQueue;

    private Admin admin;

    private DataStore() {
        applicants = new ArrayList<>();
        companies = new ArrayList<>();
        jobs = new ArrayList<>();
        applications = new ArrayList<>();
        emailIndex = new HashMap<>();
        activeSessions = new HashMap<>();
        recentlyViewedJobs = new Stack<>();
        applicationQueue = new LinkedList<>();
    }

    public static synchronized DataStore getInstance() {
        if (instance == null) {
            instance = new DataStore();
        }
        return instance;
    }

    public List<Applicant> getApplicants() { return applicants; }
    public List<Company> getCompanies() { return companies; }
    public List<Job> getJobs() { return jobs; }
    public List<Application> getApplications() { return applications; }
    public Map<String, User> getEmailIndex() { return emailIndex; }
    public Map<String, User> getActiveSessions() { return activeSessions; }
    public Stack<Job> getRecentlyViewedJobs() { return recentlyViewedJobs; }
    public Queue<Application> getApplicationQueue() { return applicationQueue; }

    public Admin getAdmin() { return admin; }

    
    public void setAdmin(Admin admin) {
        this.admin = admin;
        emailIndex.put(admin.getEmail(), admin);
    }

    
    public void pushRecentlyViewed(Job job) {
        recentlyViewedJobs.remove(job); 
        recentlyViewedJobs.push(job);
        if (recentlyViewedJobs.size() > 10) {
            recentlyViewedJobs.remove(0); 
        }
    }
}
