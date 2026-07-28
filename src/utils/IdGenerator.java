package utils;


public class IdGenerator {
    
    
    
    private static int applicantCounter = 1003;
    private static int companyCounter = 2003;
    private static int jobCounter = 3003;
    private static int applicationCounter = 4003;

    public static String nextApplicantId() { return "USR" + (applicantCounter++); }
    public static String nextCompanyId() { return "COMP" + (companyCounter++); }
    public static String nextJobId() { return "JOB" + (jobCounter++); }
    public static String nextApplicationId() { return "APL" + (applicationCounter++); }
}
