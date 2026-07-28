package ui;

import model.Applicant;
import model.Application;
import model.Job;
import model.User;
import service.ApplicantService;
import service.ApplicationService;
import service.JobService;
import utils.InputHelper;

import java.util.List;


public class ApplicantMenu {
    private final ApplicantService applicantService = new ApplicantService();
    private final JobService jobService = new JobService();
    private final ApplicationService applicationService = new ApplicationService();

    private Applicant loggedInApplicant;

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
                    browseJobs();
                    break;
                case 5:
                    searchJobs();
                    break;
                case 6:
                    applyJob();
                    break;
                case 7:
                    viewAppliedJobs();
                    break;
                case 8:
                    back = logout();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printMenu() {
        String status = (loggedInApplicant != null) ? " (Logged in as " + loggedInApplicant.getName() + ")" : "";
        System.out.println("\n--- Applicant Menu ---" + status);
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. View Profile");
        System.out.println("4. View Jobs (browse / sort)");
        System.out.println("5. Search Jobs");
        System.out.println("6. Apply Job");
        System.out.println("7. View Applied Jobs");
        System.out.println("8. Logout");
    }

    private void register() {
        System.out.println("\n--- Applicant Registration ---");
        String name = InputHelper.readLine("Enter name: ");
        String email = InputHelper.readLine("Enter email: ");
        String phone = InputHelper.readLine("Enter phone (10 digits): ");
        String password = InputHelper.readLine("Enter password (min 6 chars, letters + digits): ");
        String skills = InputHelper.readLine("Enter skills (comma separated): ");

        System.out.println(applicantService.register(name, email, phone, password, skills));
    }

    private void login() {
        if (loggedInApplicant != null) {
            System.out.println("You are already logged in.");
            return;
        }
        System.out.println("\n--- Applicant Login ---");
        String email = InputHelper.readLine("Enter email: ");
        String password = InputHelper.readLine("Enter password: ");
        User user = applicantService.login(email, password);

        if (user instanceof Applicant) {
            loggedInApplicant = (Applicant) user;
            System.out.println("Login successful. Welcome, " + loggedInApplicant.getName() + "!");

            String editChoice = InputHelper.readLine("Would you like to edit your profile now? (y/n): ");
            if (editChoice.equalsIgnoreCase("y")) {
                editProfile();
            }
        } else {
            System.out.println("ERROR: Invalid email or password.");
        }
    }

    private void viewProfile() {
        if (!requireLogin()) return;
        System.out.println("\n--- Your Profile ---");
        System.out.println(loggedInApplicant);
    }

    private void editProfile() {
        System.out.println("\n--- Edit Profile ---");
        String name = InputHelper.readLine("New name (leave blank to skip): ");
        String phone = InputHelper.readLine("New phone (leave blank to skip): ");
        String skills = InputHelper.readLine("New skills (leave blank to skip): ");
        boolean updated = applicantService.editProfile(loggedInApplicant, name, phone, skills);
        System.out.println(updated ? "Profile updated successfully." : "No changes were made.");
    }

    private void browseJobs() {
        List<Job> jobs = jobService.getAllJobs();
        if (jobs.isEmpty()) {
            System.out.println("No jobs available at the moment.");
            return;
        }
        System.out.println("Sort by: 1. None (default order)  2. Salary  3. Experience  4. Alphabetical (Title)");
        int type = InputHelper.readInt("Choice: ");

        List<Job> toShow = jobs;
        String algorithmUsed = "None";
        if (type != 1) {
            System.out.println("Order: 1. Ascending   2. Descending");
            int order = InputHelper.readInt("Choice: ");
            boolean ascending = (order == 1);

            switch (type) {
                case 2:
                    toShow = jobService.sortJobsBySalary(ascending);
                    algorithmUsed = "Bubble Sort";
                    break;
                case 3:
                    toShow = jobService.sortJobsByExperience(ascending);
                    algorithmUsed = "Merge Sort";
                    break;
                case 4:
                    toShow = jobService.sortJobsAlphabetically(ascending);
                    algorithmUsed = "Quick Sort";
                    break;
                default:
                    System.out.println("Invalid sort option, showing default order.");
            }
        }

        System.out.println("\n--- Available Jobs (" + algorithmUsed + ") ---");
        for (Job job : toShow) {
            System.out.println(job);
            jobService.recordView(job); 
        }
    }

    private void searchJobs() {
        String title = InputHelper.readLine("Enter job title to search: ");
        List<Job> results = jobService.searchJobsByTitle(title);
        if (results.isEmpty()) {
            System.out.println("No jobs found matching: " + title);
            return;
        }
        System.out.println("\n--- Search Results (Linear Search) ---");
        for (Job job : results) {
            System.out.println(job);
            jobService.recordView(job);
        }
    }

    private void applyJob() {
        if (!requireLogin()) return;
        String jobId = InputHelper.readLine("Enter Job ID to apply: ");
        Job job = jobService.findJobById(jobId); 
        System.out.println(applicationService.applyForJob(loggedInApplicant, job));
    }

    private void viewAppliedJobs() {
        if (!requireLogin()) return;
        List<Application> applications = applicationService.getApplicationsByApplicant(loggedInApplicant);
        if (applications.isEmpty()) {
            System.out.println("You have not applied to any jobs yet.");
            return;
        }
        System.out.println("\n--- Your Applications ---");
        for (Application app : applications) System.out.println(app);
    }

    private boolean logout() {
        if (loggedInApplicant != null) {
            applicantService.logout(loggedInApplicant.getEmail());
            System.out.println("Logged out successfully.");
            loggedInApplicant = null;
        } else {
            System.out.println("Returning to main menu.");
        }
        return true;
    }

    private boolean requireLogin() {
        if (loggedInApplicant == null) {
            System.out.println("ERROR: Please login first.");
            return false;
        }
        return true;
    }
}
