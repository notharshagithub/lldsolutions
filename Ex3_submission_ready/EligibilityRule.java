public interface EligibilityRule {
    void evaluate(StudentProfile profile, java.util.List<String> reasons);
}
