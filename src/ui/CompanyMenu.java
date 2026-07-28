package ui;

import model.Applicant;
import model.Application;
import model.Company;
import model.Job;
import model.User;
import service.ApplicationService;
import service.CompanyService;
import service.JobService;
import utils.InputHelper;

import java.util.List;


public class CompanyMenu {
    private final CompanyService companyService = new CompanyService();
    private final JobService jobService = new JobService();
    private final ApplicationService applicationService = new ApplicationService();

    private Company loggedInCompany;

    public void show() {
        boolean back = false;
        while (!back) {
            printMenu();
            int choice = InputHelper.readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    register();
                    break;
                case 2:
                    login();
                    break;
                case 3:
                    viewProfile();
                    break;
                case 4:
                    postJob();
                    break;
                case 5:
                    viewPostedJobs();
                    break;
                case 6:
                    viewApplicants();
                    break;
                case 7:
                    searchApplicant();
                    break;
                case 8:
                    sortApplicants();
                    break;
                case 9:
                    updateJob();
                    break;
                case 10:
                    deleteJob();
                    break;
                case 11:
                    back = logout();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printMenu() {
        String status = (loggedInCompany != null) ? " (Logged in as " + loggedInCompany.getName() + ")" : "";
        System.out.println("\n--- Company Menu ---" + status);
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. View Company Profile");
        System.out.println("4. Post Job");
        System.out.println("5. View Posted Jobs");
        System.out.println("6. View Applicants");
        System.out.println("7. Search Applicant");
        System.out.println("8. Sort Applicants");
        System.out.println("9. Update Job");
        System.out.println("10. Delete Job");
        System.out.println("11. Logout");
    }

    private void register() {
        System.out.println("\n--- Company Registration ---");
        String name = InputHelper.readLine("Enter company name: ");
        String email = InputHelper.readLine("Enter email: ");
        String phone = InputHelper.readLine("Enter phone (10 digits): ");
        String password = InputHelper.readLine("Enter password (min 6 chars, letters + digits): ");
        String industry = InputHelper.readLine("Enter industry: ");
        System.out.println(companyService.register(name, email, phone, password, industry));
    }

    private void login() {
        if (loggedInCompany != null) {
            System.out.println("You are already logged in.");
            return;
        }
        System.out.println("\n--- Company Login ---");
        String email = InputHelper.readLine("Enter email: ");
        String password = InputHelper.readLine("Enter password: ");
        User user = companyService.login(email, password);

        if (user instanceof Company) {
            loggedInCompany = (Company) user;
            System.out.println("Login successful. Welcome, " + loggedInCompany.getName() + "!");
        } else {
            System.out.println("ERROR: Invalid email or password.");
        }
    }

    private void viewProfile() {
        if (!requireLogin()) return;
        System.out.println("\n--- Company Profile ---");
        System.out.println(loggedInCompany);
    }

    private void postJob() {
        if (!requireLogin()) return;
        System.out.println("\n--- Post New Job ---");
        String title = InputHelper.readLine("Job title: ");
        double salary = InputHelper.readDouble("Salary (annual): ");
        int experience = InputHelper.readInt("Experience required (years): ");
        String description = InputHelper.readLine("Description: ");
        String location = InputHelper.readLine("Location: ");
        System.out.println(jobService.postJob(loggedInCompany, title, salary, experience, description, location));
    }

    private void updateJob() {
        if (!requireLogin()) return;
        viewPostedJobs();
        String jobId = InputHelper.readLine("Enter Job ID to update: ");
        String title = InputHelper.readLine("New title (leave blank to skip): ");
        String salaryStr = InputHelper.readLine("New salary (leave blank to skip): ");
        String expStr = InputHelper.readLine("New experience in years (leave blank to skip): ");
        String description = InputHelper.readLine("New description (leave blank to skip): ");
        String location = InputHelper.readLine("New location (leave blank to skip): ");

        Double salary = null;
        Integer experience = null;
        try {
            if (!salaryStr.isBlank()) salary = Double.parseDouble(salaryStr);
        } catch (NumberFormatException e) {
            System.out.println("Invalid salary value ignored.");
        }
        try {
            if (!expStr.isBlank()) experience = Integer.parseInt(expStr);
        } catch (NumberFormatException e) {
            System.out.println("Invalid experience value ignored.");
        }

        System.out.println(jobService.updateJob(loggedInCompany, jobId, title, salary, experience, description, location));
    }

    private void deleteJob() {
        if (!requireLogin()) return;
        viewPostedJobs();
        String jobId = InputHelper.readLine("Enter Job ID to delete: ");
        System.out.println(jobService.deleteJob(loggedInCompany, jobId));
    }

    private void viewApplicants() {
        if (!requireLogin()) return;
        viewPostedJobs();
        String jobId = InputHelper.readLine("Enter Job ID to view applicants: ");
        List<Application> applicants = applicationService.getApplicationsByJob(jobId);
        if (applicants.isEmpty()) {
            System.out.println("No applicants for this job yet.");
            return;
        }
        System.out.println("\n--- Applicants ---");
        for (Application app : applicants) System.out.println(app);
    }

    
    private void searchApplicant() {
        if (!requireLogin()) return;
        String name = InputHelper.readLine("Enter applicant name to search: ");
        List<Applicant> results = companyService.searchApplicantByName(loggedInCompany, name);
        if (results.isEmpty()) {
            System.out.println("No matching applicants found.");
            return;
        }
        System.out.println("\n--- Search Results (Linear Search) ---");
        for (Applicant a : results) System.out.println(a);
    }

    
    private void sortApplicants() {
        if (!requireLogin()) return;
        System.out.println("Order: 1. Ascending   2. Descending");
        int order = InputHelper.readInt("Choice: ");
        boolean ascending = (order == 1);

        List<Applicant> sorted = companyService.sortApplicantsByName(loggedInCompany, ascending);
        if (sorted.isEmpty()) {
            System.out.println("No applicants to sort yet.");
            return;
        }
        System.out.println("\n--- Applicants Sorted by Name (Insertion Sort) ---");
        for (Applicant a : sorted) System.out.println(a);
    }

    
    private void viewPostedJobs() {
        List<Job> jobs = companyService.getJobsByCompany(loggedInCompany);
        if (jobs.isEmpty()) {
            System.out.println("You have not posted any jobs yet.");
            return;
        }
        System.out.println("\n--- Your Posted Jobs ---");
        for (Job job : jobs) System.out.println(job);
    }

    private boolean logout() {
        if (loggedInCompany != null) {
            companyService.logout(loggedInCompany.getEmail());
            System.out.println("Logged out successfully.");
            loggedInCompany = null;
        } else {
            System.out.println("Returning to main menu.");
        }
        return true;
    }

    private boolean requireLogin() {
        if (loggedInCompany == null) {
            System.out.println("ERROR: Please login first.");
            return false;
        }
        return true;
    }
}
