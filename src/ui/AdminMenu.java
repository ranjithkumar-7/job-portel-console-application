package ui;

import model.Applicant;
import model.Application;
import model.Company;
import model.Job;
import model.User;
import service.AdminService;
import service.ApplicationService;
import service.JobService;
import utils.InputHelper;

import java.util.List;


public class AdminMenu {
    private final AdminService adminService = new AdminService();
    private final JobService jobService = new JobService();
    private final ApplicationService applicationService = new ApplicationService();

    private boolean loggedIn = false;
    private String adminEmail;

    public void show() {
        boolean back = false;
        while (!back) {
            printMenu();
            int choice = InputHelper.readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    viewApplicants();
                    break;
                case 3:
                    viewCompanies();
                    break;
                case 4:
                    viewJobs();
                    break;
                case 5:
                    viewApplications();
                    break;
                case 6:
                    searchCompany();
                    break;
                case 7:
                    searchApplicant();
                    break;
                case 8:
                    sortCompanies();
                    break;
                case 9:
                    sortJobs();
                    break;
                case 10:
                    deleteApplicant();
                    break;
                case 11:
                    deleteCompany();
                    break;
                case 12:
                    deleteJob();
                    break;
                case 13:
                    dashboard();
                    break;
                case 14:
                    back = logout();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printMenu() {
        String status = loggedIn ? " (Logged in)" : "";
        System.out.println("\n--- Admin Menu ---" + status);
        System.out.println("1. Login");
        System.out.println("2. View Applicants");
        System.out.println("3. View Companies");
        System.out.println("4. View Jobs");
        System.out.println("5. View Applications");
        System.out.println("6. Search Company");
        System.out.println("7. Search Applicant");
        System.out.println("8. Sort Companies");
        System.out.println("9. Sort Jobs");
        System.out.println("10. Delete Applicant");
        System.out.println("11. Delete Company");
        System.out.println("12. Delete Job");
        System.out.println("13. Dashboard");
        System.out.println("14. Logout");
    }

    private void login() {
        if (loggedIn) {
            System.out.println("You are already logged in.");
            return;
        }
        System.out.println("\n--- Admin Login ---");
        String email = InputHelper.readLine("Enter email: ");
        String password = InputHelper.readLine("Enter password: ");
        User user = adminService.login(email, password);

        if (user != null) {
            loggedIn = true;
            adminEmail = email;
            System.out.println("Admin login successful.");
        } else {
            System.out.println("ERROR: Invalid admin credentials.");
        }
    }

    private void viewApplicants() {
        if (!requireLogin()) return;
        List<Applicant> applicants = adminService.viewAllApplicants();
        if (applicants.isEmpty()) {
            System.out.println("No applicants registered.");
            return;
        }
        System.out.println("\n--- Registered Applicants ---");
        for (Applicant a : applicants) System.out.println(a);
    }

    private void viewCompanies() {
        if (!requireLogin()) return;
        List<Company> companies = adminService.viewAllCompanies();
        if (companies.isEmpty()) {
            System.out.println("No companies registered.");
            return;
        }
        System.out.println("\n--- Registered Companies ---");
        for (Company c : companies) System.out.println(c);
    }

    private void viewJobs() {
        if (!requireLogin()) return;
        List<Job> jobs = adminService.viewAllJobs();
        if (jobs.isEmpty()) {
            System.out.println("No jobs posted.");
            return;
        }
        System.out.println("\n--- All Jobs ---");
        for (Job j : jobs) System.out.println(j);
    }

    private void viewApplications() {
        if (!requireLogin()) return;
        List<Application> applications = applicationService.getAllApplications();
        if (applications.isEmpty()) {
            System.out.println("No applications submitted yet.");
            return;
        }
        System.out.println("\n--- All Applications ---");
        for (Application app : applications) System.out.println(app);
    }

    
    private void searchCompany() {
        if (!requireLogin()) return;
        String name = InputHelper.readLine("Enter company name to search: ");
        List<Company> results = adminService.searchCompanyByName(name);
        if (results.isEmpty()) {
            System.out.println("No matching companies found.");
            return;
        }
        System.out.println("\n--- Search Results (Linear Search) ---");
        for (Company c : results) System.out.println(c);
    }

    
    private void searchApplicant() {
        if (!requireLogin()) return;
        String id = InputHelper.readLine("Enter Applicant ID to search: ");
        Applicant result = adminService.searchApplicantById(id);
        if (result == null) {
            System.out.println("No applicant found with ID: " + id);
            return;
        }
        System.out.println("\n--- Search Result (Binary Search) ---");
        System.out.println(result);
    }

    
    private void sortCompanies() {
        if (!requireLogin()) return;
        System.out.println("Order: 1. Ascending   2. Descending");
        int order = InputHelper.readInt("Choice: ");
        boolean ascending = (order == 1);

        List<Company> sorted = adminService.sortCompaniesByName(ascending);
        if (sorted.isEmpty()) {
            System.out.println("No companies to sort.");
            return;
        }
        System.out.println("\n--- Companies Sorted by Name (Selection Sort) ---");
        for (Company c : sorted) System.out.println(c);
    }

    
    private void sortJobs() {
        if (!requireLogin()) return;
        if (adminService.viewAllJobs().isEmpty()) {
            System.out.println("No jobs available to sort.");
            return;
        }
        System.out.println("Sort by: 1. Salary (Bubble Sort)  2. Experience (Merge Sort)  3. Alphabetical (Quick Sort)");
        int type = InputHelper.readInt("Choice: ");
        System.out.println("Order: 1. Ascending   2. Descending");
        int order = InputHelper.readInt("Choice: ");
        boolean ascending = (order == 1);

        List<Job> sorted;
        String algorithmUsed;
        switch (type) {
            case 1:
                sorted = jobService.sortJobsBySalary(ascending);
                algorithmUsed = "Bubble Sort";
                break;
            case 2:
                sorted = jobService.sortJobsByExperience(ascending);
                algorithmUsed = "Merge Sort";
                break;
            case 3:
                sorted = jobService.sortJobsAlphabetically(ascending);
                algorithmUsed = "Quick Sort";
                break;
            default:
                System.out.println("Invalid sort option.");
                return;
        }

        System.out.println("\n--- Sorted Jobs (" + algorithmUsed + ") ---");
        for (Job job : sorted) System.out.println(job);
    }

    private void deleteApplicant() {
        if (!requireLogin()) return;
        viewApplicants();
        String id = InputHelper.readLine("Enter Applicant ID to delete: ");
        System.out.println(adminService.deleteApplicant(id));
    }

    private void deleteCompany() {
        if (!requireLogin()) return;
        viewCompanies();
        String id = InputHelper.readLine("Enter Company ID to delete: ");
        System.out.println(adminService.deleteCompany(id));
    }

    private void deleteJob() {
        if (!requireLogin()) return;
        viewJobs();
        String id = InputHelper.readLine("Enter Job ID to delete: ");
        System.out.println(adminService.deleteJob(id));
    }

    private void dashboard() {
        if (!requireLogin()) return;
        System.out.println("\n" + adminService.getDashboardSummary());
    }

    private boolean logout() {
        if (loggedIn) {
            adminService.logout(adminEmail);
            System.out.println("Admin logged out successfully.");
            loggedIn = false;
            adminEmail = null;
        } else {
            System.out.println("Returning to main menu.");
        }
        return true;
    }

    private boolean requireLogin() {
        if (!loggedIn) {
            System.out.println("ERROR: Please login as admin first.");
            return false;
        }
        return true;
    }
}
