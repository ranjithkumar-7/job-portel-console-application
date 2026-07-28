import data.SampleData;
import ui.MainMenu;


public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Starting TalentStream Job Portal...");
            SampleData.load();

            System.out.println("Sample data loaded: 3 Companies, 3 Applicants, 3 Jobs, 3 Applications.");
            System.out.println("Admin login -> email: admin@talentstream.com | password: Admin@123");

            MainMenu mainMenu = new MainMenu();
            mainMenu.start();
        } catch (Exception e) {
            System.out.println("A fatal error occurred: " + e.getMessage());
        }
    }
}
