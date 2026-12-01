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



        System.out.println("=====================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("=====================================");

        System.out.println();

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        
        System.out.println();

        EligibilityChecker check = new EligibilityChecker();
        boolean result = check.evaluation(candidate, job);

       
        System.out.println();

        String res = (result) ? "ELIGIBLE" : "NOT ELIGIBLE";
        System.out.println("Final Result: " + res);

        System.out.println("=====================================");

        sc.close();

    }
}