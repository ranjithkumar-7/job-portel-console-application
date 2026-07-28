package ui;

import utils.InputHelper;


public class MainMenu {
    private final ApplicantMenu applicantMenu = new ApplicantMenu();
    private final CompanyMenu companyMenu = new CompanyMenu();
    private final AdminMenu adminMenu = new AdminMenu();

    public void start() {
        boolean running = true;
        while (running) {
            printHeader();
            int choice = InputHelper.readInt("Enter your choice: ");
            switch (choice) {
                case 1:
                    applicantMenu.show();
                    break;
                case 2:
                    companyMenu.show();
                    break;
                case 3:
                    adminMenu.show();
                    break;
                case 4:
                    System.out.println("Thank you for using TalentStream. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void printHeader() {
        System.out.println("\n==========================");
        System.out.println(" TALENTSTREAM JOB PORTAL");
        System.out.println("==========================");
        System.out.println("1. Applicant");
        System.out.println("2. Company");
        System.out.println("3. Admin");
        System.out.println("4. Exit");
    }
}
