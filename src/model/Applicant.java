package model;

import java.util.ArrayList;
import java.util.List;


public class Applicant extends User {
    private String skills;
    private final List<String> appliedJobIds;

    public Applicant(String id, String name, String email, String phone, String password, String skills) {
        super(id, name, email, phone, password);
        this.skills = skills;
        this.appliedJobIds = new ArrayList<>();
    }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public List<String> getAppliedJobIds() { return appliedJobIds; }
    public void addAppliedJob(String jobId) { appliedJobIds.add(jobId); }
    public boolean hasApplied(String jobId) { return appliedJobIds.contains(jobId); }

    @Override
    public String getRole() { return "APPLICANT"; }

    @Override
    public String toString() {
        return super.toString() + ", Skills: " + skills + ", Applications: " + appliedJobIds.size();
    }
}
