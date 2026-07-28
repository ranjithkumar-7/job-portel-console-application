package data;

import model.Admin;
import model.Applicant;
import model.Application;
import model.Company;
import model.Job;
import service.DataStore;


public class SampleData {

    public static void load() {
        DataStore store = DataStore.getInstance();

        
        Admin admin = new Admin("ADMIN1", "Super Admin", "admin@talentstream.com", "9999999999", "Admin@123");
        store.setAdmin(admin);

        
        Company techNova = new Company("COMP2000", "TechNova Solutions", "hr@technova.com", "9876543210", "Tech@123", "Information Technology");
        Company greenLeaf = new Company("COMP2001", "GreenLeaf Foods", "careers@greenleaf.com", "9876543211", "Green@123", "Food & Beverage");
        Company skylineBank = new Company("COMP2002", "Skyline Bank", "jobs@skylinebank.com", "9876543212", "Sky@1234", "Banking & Finance");

        store.getCompanies().add(techNova);
        store.getCompanies().add(greenLeaf);
        store.getCompanies().add(skylineBank);
        store.getEmailIndex().put(techNova.getEmail(), techNova);
        store.getEmailIndex().put(greenLeaf.getEmail(), greenLeaf);
        store.getEmailIndex().put(skylineBank.getEmail(), skylineBank);

        
        Applicant aarav = new Applicant("USR1000", "Aarav Sharma", "aarav.sharma@mail.com", "9000000001", "Pass@123", "Java, Spring, SQL");
        Applicant divya = new Applicant("USR1001", "Divya Menon", "divya.menon@mail.com", "9000000002", "Pass@456", "Python, Data Analysis");
        Applicant rohan = new Applicant("USR1002", "Rohan Iyer", "rohan.iyer@mail.com", "9000000003", "Pass@789", "Accounting, Excel, Finance");

        store.getApplicants().add(aarav);
        store.getApplicants().add(divya);
        store.getApplicants().add(rohan);
        store.getEmailIndex().put(aarav.getEmail(), aarav);
        store.getEmailIndex().put(divya.getEmail(), divya);
        store.getEmailIndex().put(rohan.getEmail(), rohan);

        
        Job javaDev = new Job("JOB3000", "Java Developer", techNova.getId(), techNova.getName(),
                850000, 2, "Build and maintain backend services in core Java and Spring.", "Bengaluru");
        Job dataAnalyst = new Job("JOB3001", "Data Analyst", greenLeaf.getId(), greenLeaf.getName(),
                650000, 1, "Analyze sales and supply chain data to support business decisions.", "Chennai");
        Job financeExec = new Job("JOB3002", "Finance Executive", skylineBank.getId(), skylineBank.getName(),
                720000, 3, "Handle account reconciliation and financial reporting.", "Mumbai");

        store.getJobs().add(javaDev);
        store.getJobs().add(dataAnalyst);
        store.getJobs().add(financeExec);
        techNova.addPostedJob(javaDev.getJobId());
        greenLeaf.addPostedJob(dataAnalyst.getJobId());
        skylineBank.addPostedJob(financeExec.getJobId());

        
        Application app1 = new Application("APL4000", javaDev.getJobId(), aarav.getId(), aarav.getName(), javaDev.getTitle());
        Application app2 = new Application("APL4001", dataAnalyst.getJobId(), divya.getId(), divya.getName(), dataAnalyst.getTitle());
        Application app3 = new Application("APL4002", financeExec.getJobId(), rohan.getId(), rohan.getName(), financeExec.getTitle());

        store.getApplications().add(app1);
        store.getApplications().add(app2);
        store.getApplications().add(app3);
        store.getApplicationQueue().offer(app1);
        store.getApplicationQueue().offer(app2);
        store.getApplicationQueue().offer(app3);

        aarav.addAppliedJob(javaDev.getJobId());
        divya.addAppliedJob(dataAnalyst.getJobId());
        rohan.addAppliedJob(financeExec.getJobId());
    }
}
