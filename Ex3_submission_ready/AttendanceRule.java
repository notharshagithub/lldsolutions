public class AttendanceRule implements EligibilityRule {

    private final int minAttendance;

    public AttendanceRule(int minAttendance) {
        this.minAttendance = minAttendance;
    }

    public void evaluate(StudentProfile profile, java.util.List<String> reasons) {
        if (profile.attendance < minAttendance) {
            reasons.add("attendance below " + minAttendance);
        }
    }
}
