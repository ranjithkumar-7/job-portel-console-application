package service;

import dsa.Comparer;
import dsa.InsertionSort;
import dsa.LinearSearch;
import model.Applicant;
import model.Application;
import model.Company;
import model.Job;
import model.User;
import utils.IdGenerator;
import utils.Validator;

import java.util.ArrayList;
import java.util.List;


public class CompanyService implements AuthService {
    private final DataStore store = DataStore.getInstance();
    private final ApplicationService applicationService = new ApplicationService();

    public String register(String name, String email, String phone, String password, String industry) {
        if (!Validator.isNotEmpty(name)) return "ERROR: Company name cannot be empty.";
        if (!Validator.isValidEmail(email)) return "ERROR: Invalid email format.";
        if (!Validator.isValidPhone(phone)) return "ERROR: Phone number must be exactly 10 digits.";
        if (!Validator.isValidPassword(password)) return "ERROR: Password must be at least 6 characters and contain letters and digits.";
        if (store.getEmailIndex().containsKey(email)) return "ERROR: Email already registered.";

        String id = IdGenerator.nextCompanyId();
        Company company = new Company(id, name, email, phone, password, industry);
        store.getCompanies().add(company);
        store.getEmailIndex().put(email, company);
        return "SUCCESS: Registration successful! Your Company ID is " + id;
    }

    @Override
    public User login(String email, String password) {
        User user = store.getEmailIndex().get(email);
        if (user instanceof Company && user.getPassword().equals(password)) {
            store.getActiveSessions().put(email, user);
            return user;
        }
        return null;
    }

    @Override
    public void logout(String email) {
        store.getActiveSessions().remove(email);
    }

    public List<Job> getJobsByCompany(Company company) {
        List<Job> result = new ArrayList<>();
        for (Job job : store.getJobs()) {
            if (job.getCompanyId().equals(company.getId())) result.add(job);
        }
        return result;
    }

    public List<Company> getAllCompanies() { return store.getCompanies(); }

    
    public List<Applicant> getApplicantsForCompany(Company company) {
        List<Applicant> result = new ArrayList<>();
        List<Job> companyJobs = getJobsByCompany(company);

        for (Job job : companyJobs) {
            List<Application> apps = applicationService.getApplicationsByJob(job.getJobId());
            for (Application app : apps) {
                Applicant applicant = findApplicantById(app.getApplicantId());
                if (applicant != null && !result.contains(applicant)) {
                    result.add(applicant);
                }
            }
        }
        return result;
    }

    private Applicant findApplicantById(String applicantId) {
        for (Applicant a : store.getApplicants()) {
            if (a.getId().equals(applicantId)) return a;
        }
        return null;
    }

    
    public List<Applicant> searchApplicantByName(Company company, String name) {
        List<Applicant> companyApplicants = getApplicantsForCompany(company);
        return LinearSearch.search(companyApplicants, name, Applicant::getName);
    }

    
    public List<Applicant> sortApplicantsByName(Company company, boolean ascending) {
        List<Applicant> companyApplicants = getApplicantsForCompany(company);
        Comparer<Applicant> comparer = ascending
                ? (a, b) -> a.getName().compareToIgnoreCase(b.getName())
                : (a, b) -> b.getName().compareToIgnoreCase(a.getName());
        InsertionSort.sort(companyApplicants, comparer);
        return companyApplicants;
    }
}
