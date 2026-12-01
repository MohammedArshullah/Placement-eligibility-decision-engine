public class EligibilityChecker {
    private EligibilityRule[] rules;

    public EligibilityChecker() {
        rules = new EligibilityRule[] {new PercentageRule(), new BacklogsRule(), new GraduationYearRule()};
    }

    public boolean evaluation(Candidate candidate, Job job) {
    boolean eligibility = true;

        for(int i=0; i<rules.length;i++) {
            if(rules[i].check(candidate, job)){
                System.out.println(rules[i].getRuleName() + ": Pass" );
            } else {
                System.out.println(rules[i].getRuleName() + ": Pass" );
                eligibility = false;
            }
        }
        return eligibility;
    }
}
