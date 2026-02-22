public class CreditsRule implements EligibilityRule {

    private final int minCredits;

    public CreditsRule(int minCredits) {
        this.minCredits = minCredits;
    }

    public void evaluate(StudentProfile profile, java.util.List<String> reasons) {
        if (profile.credits < minCredits) {
            reasons.add("credits below " + minCredits);
        }
    }
}
