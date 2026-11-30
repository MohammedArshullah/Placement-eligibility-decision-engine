import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("Placement Eligibility Decision Engine");

        Scanner sc = new Scanner(System.in);

        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationyear = sc.nextInt();

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationyear);

        Job job = new Job("Infosis", "Java Developer", 65.0, 0, 2026);

        boolean percentagePass = candidate.getPercentage() >= job.getMinimumPercentage();
        boolean backlogsPass  = candidate.getBacklogs() <= job.getMaximumBacklogs();
        boolean graduationYearPass = candidate.getGraduationyear() == job.getRequiredGraduationYear();

        boolean eligibility = percentagePass && backlogsPass && graduationYearPass;

        System.out.println("=====================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("=====================================");

        System.out.println();

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        
        System.out.println();

        String res = percentagePass? "PASS" : "FAIL";
        System.out.println("Percentage      : " + res);
        res = backlogsPass? "PASS" : "FAIL";
        System.out.println("Backlogs        : " + res);
        res = graduationYearPass? "PASS" : "FAIL";
        System.out.println("Graduation Year : " + res);

        System.out.println();

        res = eligibility? "ELIGIBLE" : "NOT ELIGIBLE";
        System.out.println("Final Result: " + res);

        System.out.println("=====================================");

        sc.close();

    }
}