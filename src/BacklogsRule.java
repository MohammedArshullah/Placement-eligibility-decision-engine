public class BacklogsRule extends EligibilityRule {
    @Override 
    public String getRuleName() {
        return "Baclogs";
    }

    @Override 
    public boolean check(Candidate candidate, Job job) {
        return candidate.getBacklogs() <= job.getMaximumBacklogs();
    }
}
