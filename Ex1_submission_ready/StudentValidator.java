import java.util.*;

public class StudentValidator {

    public List<String> validate(StudentInput input) {
        List<String> errors = new ArrayList<>();

        if (input.name == null || input.name.isBlank()) errors.add("name is required");
        if (input.email == null || input.email.isBlank() || !input.email.contains("@")) errors.add("email is invalid");
        if (input.phone == null || input.phone.isBlank() || !input.phone.chars().allMatch(Character::isDigit)) errors.add("phone is invalid");
        if (!("CSE".equals(input.program) || "AI".equals(input.program) || "SWE".equals(input.program)))
            errors.add("program is invalid");

        return errors;
    }
}
