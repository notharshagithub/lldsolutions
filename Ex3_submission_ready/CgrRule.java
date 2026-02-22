public class CgrRule implements EligibilityRule {

    private final double minCgr;

    public CgrRule(double minCgr) {
        this.minCgr = minCgr;
    }

    public void evaluate(StudentProfile profile, java.util.List<String> reasons) {
        if (profile.cgr < minCgr) {
            reasons.add("cgr below " + String.format("%.2f", minCgr));
        }
    }
}
