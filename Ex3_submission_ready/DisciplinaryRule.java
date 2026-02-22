public class DisciplinaryRule implements EligibilityRule {

    public void evaluate(StudentProfile profile, java.util.List<String> reasons) {
        if (!"NONE".equals(profile.flag)) {
            reasons.add("disciplinary flag present");
        }
    }
}
