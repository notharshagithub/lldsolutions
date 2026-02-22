import java.util.*;

public class OnboardingService {

    private final StudentRepository repository;
    private final StudentParser parser = new StudentParser();
    private final StudentValidator validator = new StudentValidator();
    private final OnboardingPrinter printer = new OnboardingPrinter();

    public OnboardingService(FakeDb db) {
        this.repository = new FakeDbRepository(db);
    }

    public void registerFromRawInput(String raw) {

        printer.printInput(raw);

        StudentInput input = parser.parse(raw);

        List<String> errors = validator.validate(input);
        if (!errors.isEmpty()) {
            printer.printErrors(errors);
            return;
        }

        String id = IdUtil.nextStudentId(repository.count());
        StudentRecord rec = new StudentRecord(id, input.name, input.email, input.phone, input.program);

        repository.save(rec);

        printer.printSuccess(id, repository.count(), rec);
    }
}
