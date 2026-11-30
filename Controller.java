import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Controller {
    public static final String STUDENT = "student";
    public static final String ACADEMIC_DEGREE = "academic_degree";
    public static final String FIELD_OF_WORK = "field_of_work";
    public static final String INTERNSHIP_PROGRAM = "internship_program";
    public static final String INTERNSHIP_BRANCH = "internship_branch";

    public static List<String> getFilterOptions(String table) {
        Set<String> options = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);

        if (STUDENT.equals(table)) {
            for (Student s : JavaSQL.getStudentRecord(JavaSQL.itemsS, 0, "", 0, 0, "", "", 0)) {
                addOption(options, s.getUniversity());
            }
        } else if (ACADEMIC_DEGREE.equals(table)) {
            Map<Integer, String> fieldNames = getFieldNames();
            for (AcademicDegreeProgram a : JavaSQL.getAcademicDegreeProgramRecord(JavaSQL.itemsAD, 0, "", 0)) {
                addOption(options, fieldNames.get(a.getFieldID()));
            }
        } else if (FIELD_OF_WORK.equals(table)) {
            for (FieldOfWork f : JavaSQL.getFieldOfWorkRecord(JavaSQL.itemsF, 0, "", "")) {
                addOption(options, f.getCategory());
            }
        } else if (INTERNSHIP_PROGRAM.equals(table)) {
            Map<Integer, String> fieldNames = getFieldNames();
            for (InternshipProgram p : JavaSQL.getInternshipProgramRecord(JavaSQL.itemsIP, 0, "", 0, 0, null, null, null, null, 0, "")) {
                addOption(options, fieldNames.get(p.getFieldID()));
            }
        } else if (INTERNSHIP_BRANCH.equals(table)) {
            for (InternshipBranch b : JavaSQL.getInternshipBranchRecord(JavaSQL.itemsIB, 0, "", "")) {
                addOption(options, b.getLocation());
            }
        }

        return new ArrayList<>(options);
    }

    public static Result addRecord(String table, Map<String, String> data) {
        return Result.fail("Not implemented yet.");
    }

    public static Result deleteRecord(String table, String id) {
        return Result.fail("Not implemented yet.");
    }

    public static Result updateRecord(String table, String id, Map<String, String> data) {
        return Result.fail("Not implemented yet.");
    }

    private static Map<Integer, String> getFieldNames() {
        Map<Integer, String> names = new HashMap<>();
        for (FieldOfWork f : JavaSQL.getFieldOfWorkRecord(JavaSQL.itemsF, 0, "", "")) {
            names.put(f.getFieldID(), f.getFieldName());
        }
        return names;
    }

    private static void addOption(Set<String> options, String value) {
        if (value != null && !value.isBlank()) {
            options.add(value.trim());
        }
    }
}
