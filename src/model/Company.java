package model;

import java.util.ArrayList;
import java.util.List;


public class Company extends User {
    private String industry;
    private final List<String> postedJobIds;

    public Company(String id, String name, String email, String phone, String password, String industry) {
        super(id, name, email, phone, password);
        this.industry = industry;
        this.postedJobIds = new ArrayList<>();
    }

    public String getIndustry() { return industry; }
    public void setIndustry(String industry) { this.industry = industry; }

    public List<String> getPostedJobIds() { return postedJobIds; }
    public void addPostedJob(String jobId) { postedJobIds.add(jobId); }
    public void removePostedJob(String jobId) { postedJobIds.remove(jobId); }

    @Override
    public String getRole() { return "COMPANY"; }

    @Override
    public String toString() {
        return super.toString() + ", Industry: " + industry + ", Jobs Posted: " + postedJobIds.size();
    }
}
