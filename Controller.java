import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/* Controller for the appliaction */
public class Controller {
    public static final String STUDENT = "student";
    public static final String STUDENT_DEG = "student_degree";
    public static final String ACADEMIC_DEGREE = "academic_degree";
    public static final String FIELD_OF_WORK = "field_of_work";
    public static final String INTERNSHIP_PROGRAM = "internship_program";
    public static final String INTERNSHIP_BRANCH = "internship_branch";

    public static List<String> getFilterOptions(String table) {
        Set<String> options = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        Map<Integer, String> fieldNames;

        if (STUDENT.equals(table)) {
            for (Student s : JavaSQL.getStudentRecord(JavaSQL.itemsS, 0, "", 0, 0, "", "", 0)) {
                addOption(options, s.getUniversity());
            }
        } else if (STUDENT_DEG.equals(table)){
            for (Student s : JavaSQL.getStudentRecord(JavaSQL.itemsS, 0, "", 0, 0, "", "", 0)) {
                addOption(options, String.valueOf(s.getDegreeProgramID()));
            }

        }else if (ACADEMIC_DEGREE.equals(table)) {
            fieldNames = getFieldNames();
            for (AcademicDegreeProgram a : JavaSQL.getAcademicDegreeProgramRecord(JavaSQL.itemsAD, 0, "", 0)) {
                addOption(options, fieldNames.get(a.getFieldID()));
            }
        } else if (FIELD_OF_WORK.equals(table)) {
            for (FieldOfWork f : JavaSQL.getFieldOfWorkRecord(JavaSQL.itemsF, 0, "", "")) {
                addOption(options, f.getCategory());
            }
        } else if (INTERNSHIP_PROGRAM.equals(table)) {
            fieldNames = getFieldNames();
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
        if (data == null) {
            return Result.fail("No data was given.");
        }

        try {
            if (STUDENT.equals(table)) {
                return addStudent(data);
            } else if (ACADEMIC_DEGREE.equals(table)) {
                return addAcademicDegree(data);
            } else if (FIELD_OF_WORK.equals(table)) {
                return addFieldOfWork(data);
            } else if (INTERNSHIP_PROGRAM.equals(table)) {
                return addInternshipProgram(data);
            } else if (INTERNSHIP_BRANCH.equals(table)) {
                return addInternshipBranch(data);
            }
            return Result.fail("Unknown table: " + table);
        } catch (IllegalArgumentException e) {
            return Result.fail(e.getMessage());
        } catch (RuntimeException e) {
            e.printStackTrace();
            return Result.fail("Something went wrong with the database!");
        }
    }

    public static Result deleteRecord(String table, String id) {
        int recordId;

        try {
            recordId = parseId(id);

            if (STUDENT.equals(table)) {
                return deleteStudent(recordId);
            } else if (ACADEMIC_DEGREE.equals(table)) {
                return deleteAcademicDegree(recordId);
            } else if (FIELD_OF_WORK.equals(table)) {
                return deleteFieldOfWork(recordId);
            } else if (INTERNSHIP_PROGRAM.equals(table)) {
                return deleteInternshipProgram(recordId);
            } else if (INTERNSHIP_BRANCH.equals(table)) {
                return deleteInternshipBranch(recordId);
            }
            return Result.fail("Unknown table: " + table);
        } catch (IllegalArgumentException e) {
            return Result.fail(e.getMessage());
        } catch (RuntimeException e) {
            e.printStackTrace();
            return Result.fail("Something went wrong with the database!");
        }
    }

    public static Result updateRecord(String table, String id, Map<String, String> data) {
        int recordId;

        if (data == null) {
            return Result.fail("No data was given.");
        }

        try {
            recordId = parseId(id);

            if (STUDENT.equals(table)) {
                return updateStudent(recordId, data);
            } else if (ACADEMIC_DEGREE.equals(table)) {
                return updateAcademicDegree(recordId, data);
            } else if (FIELD_OF_WORK.equals(table)) {
                return updateFieldOfWork(recordId, data);
            } else if (INTERNSHIP_PROGRAM.equals(table)) {
                return updateInternshipProgram(recordId, data);
            } else if (INTERNSHIP_BRANCH.equals(table)) {
                return updateInternshipBranch(recordId, data);
            }
            return Result.fail("Unknown table: " + table);
        } catch (IllegalArgumentException e) {
            return Result.fail(e.getMessage());
        } catch (RuntimeException e) {
            e.printStackTrace();
            return Result.fail("Something went wrong with the database!");
        }
    }

    private static Result addStudent(Map<String, String> data) {
        String name = requiredText(data, "student_name", "Name", 70);
        int degreeId = requiredNumber(data, "degree_program_id", "Degree program ID");
        int age = requiredNumber(data, "age", "Age");
        String location = optionalText(data, "location", "Location", 70);
        String university = optionalText(data, "university", "University", 70);
        int yearLevel = requiredNumber(data, "year_level", "Year level");
        int before = countRows(STUDENT);

        requireAcademicDegree(degreeId);

        JavaSQL.addStudentRecord(name, degreeId, age, location, university, yearLevel);
        return added(STUDENT, before, "Student");
    }

    private static Result addAcademicDegree(Map<String, String> data) {
        String name = requiredText(data, "degree_program_name", "Degree program name", 100);
        int fieldId = requiredNumber(data, "field_id", "Field ID");
        int before = countRows(ACADEMIC_DEGREE);

        requireFieldOfWork(fieldId);

        JavaSQL.addAcademicDegreeRecord(name, fieldId);
        return added(ACADEMIC_DEGREE, before, "Degree program");
    }

    private static Result addFieldOfWork(Map<String, String> data) {
        String name = requiredText(data, "field_name", "Field name", 45);
        String category = requiredText(data, "category", "Category", 2).toUpperCase();
        int before = countRows(FIELD_OF_WORK);

        JavaSQL.addFieldOfWorkRecord(name, category);
        return added(FIELD_OF_WORK, before, "Field of work");
    }

    private static Result addInternshipProgram(Map<String, String> data) {
        String name = requiredText(data, "program_name", "Program name", 80);
        int fieldId = requiredNumber(data, "field_id", "Field ID");
        int branchId = requiredNumber(data, "branch_id", "Branch ID");
        LocalDate internshipStart = requiredDate(data, "internship_start_date", "Internship start date");
        LocalDate internshipEnd = requiredDate(data, "internship_end_date", "Internship end date");
        LocalDate applicationStart = requiredDate(data, "application_start_date", "Application start date");
        LocalDate applicationEnd = requiredDate(data, "application_end_date", "Application end date");
        int yearLevel = requiredNumber(data, "required_year_level", "Required year level");
        int before = countRows(INTERNSHIP_PROGRAM);

        checkDateOrder(internshipStart, internshipEnd, applicationStart, applicationEnd);
        requireFieldOfWork(fieldId);
        requireInternshipBranch(branchId);

        JavaSQL.addInternshipProgramRecord(name, fieldId, branchId, internshipStart, internshipEnd, applicationStart, applicationEnd, yearLevel);
        return added(INTERNSHIP_PROGRAM, before, "Internship program");
    }

    private static Result addInternshipBranch(Map<String, String> data) {
        String name = requiredText(data, "branch_name", "Branch name", 45);
        String location = requiredText(data, "location", "Location", 45);
        int before = countRows(INTERNSHIP_BRANCH);

        JavaSQL.addInternshipBranchRecord(name, location);
        return added(INTERNSHIP_BRANCH, before, "Branch");
    }

    private static Result deleteStudent(int id) {
        if (findStudent(id) == null) {
            return notFound("student", id);
        }

        JavaSQL.delStudentRecord(id, "", 0, 0, "", "", 0);
        return deleted(findStudent(id) == null, "Student", id);
    }

    private static Result deleteAcademicDegree(int id) {
        int students = JavaSQL.getStudentRecord(JavaSQL.itemsS, 0, "", id, 0, "", "", 0).size();

        if (findAcademicDegree(id) == null) {
            return notFound("degree program", id);
        }
        if (students > 0) {
            return Result.fail("Degree program " + id + " can't be deleted. " + students + " student(s) are still taking it.");
        }

        JavaSQL.delAcademicDegreeProgramRecord(id, "", 0);
        return deleted(findAcademicDegree(id) == null, "Degree program", id);
    }

    private static Result deleteFieldOfWork(int id) {
        int degrees = JavaSQL.getAcademicDegreeProgramRecord(JavaSQL.itemsAD, 0, "", id).size();
        int programs = JavaSQL.getInternshipProgramRecord(JavaSQL.itemsIP, 0, "", id, 0, null, null, null, null, 0, "").size();

        if (findFieldOfWork(id) == null) {
            return notFound("field of work", id);
        }
        if (degrees > 0 || programs > 0) {
            return Result.fail("Field of work " + id + " can't be deleted. " + degrees + " degree program(s) and " + programs + " internship program(s) still use it.");
        }

        JavaSQL.delFieldOfWorkRecord(id, "", "");
        return deleted(findFieldOfWork(id) == null, "Field of work", id);
    }

    private static Result deleteInternshipProgram(int id) {
        if (findInternshipProgram(id) == null) {
            return notFound("internship program", id);
        }

        JavaSQL.delInternshipProgramRecord(id, "", 0, 0, null, null, null, null, 0, "");
        return deleted(findInternshipProgram(id) == null, "Internship program", id);
    }

    private static Result deleteInternshipBranch(int id) {
        int programs = JavaSQL.getInternshipProgramRecord(JavaSQL.itemsIP, 0, "", 0, id, null, null, null, null, 0, "").size();

        if (findInternshipBranch(id) == null) {
            return notFound("branch", id);
        }
        if (programs > 0) {
            return Result.fail("Branch " + id + " can't be deleted. " + programs + " internship program(s) are still there.");
        }

        JavaSQL.delInternshipBranchRecord(id, "", "");
        return deleted(findInternshipBranch(id) == null, "Branch", id);
    }

    private static Result updateStudent(int id, Map<String, String> data) {
        String name = optionalText(data, "student_name", "Name", 70);
        int degreeId = optionalNumber(data, "degree_program_id", "Degree program ID");
        int age = optionalNumber(data, "age", "Age");
        String location = optionalText(data, "location", "Location", 70);
        String university = optionalText(data, "university", "University", 70);
        int yearLevel = optionalNumber(data, "year_level", "Year level");
        Student s;
        boolean saved;

        if (findStudent(id) == null) {
            return notFound("student", id);
        }
        if (name.isEmpty() && degreeId == 0 && age == 0 && location.isEmpty() && university.isEmpty() && yearLevel == 0) {
            return nothingToUpdate();
        }
        if (degreeId != 0) {
            requireAcademicDegree(degreeId);
        }

        JavaSQL.updStudentRecord(id, "", 0, 0, "", "", 0, 0, name, degreeId, age, location, university, yearLevel);

        s = findStudent(id);
        saved = s != null && wasSaved(name, s.getStudentName()) && wasSaved(degreeId, s.getDegreeProgramID()) && wasSaved(age, s.getAge()) && wasSaved(location, s.getLocation()) && wasSaved(university, s.getUniversity()) && wasSaved(yearLevel, s.getYearLevel());
        return updated(saved, "Student", id);
    }

    private static Result updateAcademicDegree(int id, Map<String, String> data) {
        String name = optionalText(data, "degree_program_name", "Degree program name", 100);
        int fieldId = optionalNumber(data, "field_id", "Field ID");
        AcademicDegreeProgram a;
        boolean saved;

        if (findAcademicDegree(id) == null) {
            return notFound("degree program", id);
        }
        if (name.isEmpty() && fieldId == 0) {
            return nothingToUpdate();
        }
        if (fieldId != 0) {
            requireFieldOfWork(fieldId);
        }

        JavaSQL.updAcademicDegreeProgramRecord(id, "", 0, 0, name, fieldId);

        a = findAcademicDegree(id);
        saved = a != null && wasSaved(name, a.getDegreeProgramName()) && wasSaved(fieldId, a.getFieldID());
        return updated(saved, "Degree program", id);
    }

    private static Result updateFieldOfWork(int id, Map<String, String> data) {
        String name = optionalText(data, "field_name", "Field name", 45);
        String category = optionalText(data, "category", "Category", 2).toUpperCase();
        FieldOfWork f;
        boolean saved;

        if (findFieldOfWork(id) == null) {
            return notFound("field of work", id);
        }
        if (name.isEmpty() && category.isEmpty()) {
            return nothingToUpdate();
        }

        JavaSQL.updFieldOfWorkRecord(id, "", "", 0, name, category);

        f = findFieldOfWork(id);
        saved = f != null && wasSaved(name, f.getFieldName()) && wasSaved(category, f.getCategory());
        return updated(saved, "Field of work", id);
    }

    private static Result updateInternshipProgram(int id, Map<String, String> data) {
        InternshipProgram old = findInternshipProgram(id);
        String name = optionalText(data, "program_name", "Program name", 80);
        int fieldId = optionalNumber(data, "field_id", "Field ID");
        int branchId = optionalNumber(data, "branch_id", "Branch ID");
        LocalDate internshipStart = optionalDate(data, "internship_start_date", "Internship start date");
        LocalDate internshipEnd = optionalDate(data, "internship_end_date", "Internship end date");
        LocalDate applicationStart = optionalDate(data, "application_start_date", "Application start date");
        LocalDate applicationEnd = optionalDate(data, "application_end_date", "Application end date");
        int yearLevel = optionalNumber(data, "required_year_level", "Required year level");
        InternshipProgram p;
        boolean saved;

        if (old == null) {
            return notFound("internship program", id);
        }
        if (name.isEmpty() && fieldId == 0 && branchId == 0 && internshipStart == null && internshipEnd == null && applicationStart == null && applicationEnd == null && yearLevel == 0) {
            return nothingToUpdate();
        }
        checkDateOrder(internshipStart != null ? internshipStart : old.getInStartDate(), internshipEnd != null ? internshipEnd : old.getInEndDate(), applicationStart != null ? applicationStart : old.getApStartDate(), applicationEnd != null ? applicationEnd : old.getApEndDate());
        if (fieldId != 0) {
            requireFieldOfWork(fieldId);
        }
        if (branchId != 0) {
            requireInternshipBranch(branchId);
        }

        JavaSQL.updInternshipProgramRecord(id, "", 0, 0, null, null, null, null, 0, 0, name, fieldId, branchId, internshipStart, internshipEnd, applicationStart, applicationEnd, yearLevel);

        p = findInternshipProgram(id);
        saved = p != null && wasSaved(name, p.getProgramName()) && wasSaved(fieldId, p.getFieldID()) && wasSaved(branchId, p.getBranchID()) && wasSaved(internshipStart, p.getInStartDate()) && wasSaved(internshipEnd, p.getInEndDate()) && wasSaved(applicationStart, p.getApStartDate()) && wasSaved(applicationEnd, p.getApEndDate()) && wasSaved(yearLevel, p.getReqYrLvl());
        return updated(saved, "Internship program", id);
    }

    private static Result updateInternshipBranch(int id, Map<String, String> data) {
        String name = optionalText(data, "branch_name", "Branch name", 45);
        String location = optionalText(data, "location", "Location", 45);
        InternshipBranch b;
        boolean saved;

        if (findInternshipBranch(id) == null) {
            return notFound("branch", id);
        }
        if (name.isEmpty() && location.isEmpty()) {
            return nothingToUpdate();
        }

        JavaSQL.updInternshipBranchRecord(id, "", "", 0, name, location);

        b = findInternshipBranch(id);
        saved = b != null && wasSaved(name, b.getBranchName()) && wasSaved(location, b.getLocation());
        return updated(saved, "Branch", id);
    }

    private static Result added(String table, int before, String label) {
        if (countRows(table) > before) {
            return Result.ok(label + " added.");
        }
        return Result.fail(label + " wasn't saved. Details are in the console.");
    }

    private static Result deleted(boolean gone, String label, int id) {
        if (gone) {
            return Result.ok(label + " " + id + " deleted.");
        }
        return Result.fail(label + " " + id + " wasn't deleted. Details are in the console.");
    }

    private static Result updated(boolean saved, String label, int id) {
        if (saved) {
            return Result.ok(label + " " + id + " updated.");
        }
        return Result.fail(label + " " + id + " wasn't updated. Details are in the console.");
    }

    private static Result notFound(String label, int id) {
        return Result.fail("There's no " + label + " with ID " + id + ".");
    }

    private static Result nothingToUpdate() {
        return Result.fail("Nothing to update. Fill in at least one box.");
    }

    private static void checkDateOrder(LocalDate internshipStart, LocalDate internshipEnd, LocalDate applicationStart, LocalDate applicationEnd) {
        if (internshipEnd.isBefore(internshipStart)) {
            throw new IllegalArgumentException("The internship can't end before it starts.");
        }
        if (applicationEnd.isBefore(applicationStart)) {
            throw new IllegalArgumentException("Applications can't close before they open.");
        }
    }

    private static void requireAcademicDegree(int id) {
        if (findAcademicDegree(id) == null) {
            throw new IllegalArgumentException("There's no degree program with ID " + id + ".");
        }
    }

    private static void requireFieldOfWork(int id) {
        if (findFieldOfWork(id) == null) {
            throw new IllegalArgumentException("There's no field of work with ID " + id + ".");
        }
    }

    private static void requireInternshipBranch(int id) {
        if (findInternshipBranch(id) == null) {
            throw new IllegalArgumentException("There's no branch with ID " + id + ".");
        }
    }

    public static Student findStudent(int id) {
        return first(JavaSQL.getStudentRecord(JavaSQL.itemsS, id, "", 0, 0, "", "", 0));
    }

    public static AcademicDegreeProgram findAcademicDegree(int id) {
        return first(JavaSQL.getAcademicDegreeProgramRecord(JavaSQL.itemsAD, id, "", 0));
    }

    public static FieldOfWork findFieldOfWork(int id) {
        return first(JavaSQL.getFieldOfWorkRecord(JavaSQL.itemsF, id, "", ""));
    }

    public static InternshipProgram findInternshipProgram(int id) {
        return first(JavaSQL.getInternshipProgramRecord(JavaSQL.itemsIP, id, "", 0, 0, null, null, null, null, 0, ""));
    }

    public static InternshipBranch findInternshipBranch(int id) {
        return first(JavaSQL.getInternshipBranchRecord(JavaSQL.itemsIB, id, "", ""));
    }

    private static <T> T first(List<T> rows) {
        return rows.isEmpty() ? null : rows.get(0);
    }

    private static int countRows(String table) {
        if (STUDENT.equals(table)) {
            return JavaSQL.getStudentRecord(JavaSQL.itemsS, 0, "", 0, 0, "", "", 0).size();
        } else if (ACADEMIC_DEGREE.equals(table)) {
            return JavaSQL.getAcademicDegreeProgramRecord(JavaSQL.itemsAD, 0, "", 0).size();
        } else if (FIELD_OF_WORK.equals(table)) {
            return JavaSQL.getFieldOfWorkRecord(JavaSQL.itemsF, 0, "", "").size();
        } else if (INTERNSHIP_PROGRAM.equals(table)) {
            return JavaSQL.getInternshipProgramRecord(JavaSQL.itemsIP, 0, "", 0, 0, null, null, null, null, 0, "").size();
        } else if (INTERNSHIP_BRANCH.equals(table)) {
            return JavaSQL.getInternshipBranchRecord(JavaSQL.itemsIB, 0, "", "").size();
        }
        return 0;
    }

    private static int parseId(String id) {
        int value = toNumber(id, "ID");

        if (value == 0) {
            throw new IllegalArgumentException("ID is required.");
        }
        return value;
    }

    private static String requiredText(Map<String, String> data, String key, String label, int maxLength) {
        String value = optionalText(data, key, label, maxLength);

        if (value.isEmpty()) {
            throw new IllegalArgumentException(label + " is required.");
        }
        return value;
    }

    private static String optionalText(Map<String, String> data, String key, String label, int maxLength) {
        String value = data.get(key) == null ? "" : data.get(key).trim();

        if (value.length() > maxLength) {
            throw new IllegalArgumentException(label + " can't be longer than " + maxLength + " characters.");
        }
        return value;
    }

    private static int requiredNumber(Map<String, String> data, String key, String label) {
        int value = optionalNumber(data, key, label);

        if (value == 0) {
            throw new IllegalArgumentException(label + " is required.");
        }
        return value;
    }

    private static int optionalNumber(Map<String, String> data, String key, String label) {
        return toNumber(data.get(key), label);
    }

    private static int toNumber(String text, String label) {
        int value;

        if (text == null || text.isBlank()) {
            return 0;
        }
        try {
            value = Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a whole number.");
        }
        if (value <= 0) {
            throw new IllegalArgumentException(label + " must be more than 0.");
        }
        return value;
    }

    private static LocalDate requiredDate(Map<String, String> data, String key, String label) {
        LocalDate value = optionalDate(data, key, label);

        if (value == null) {
            throw new IllegalArgumentException(label + " is required.");
        }
        return value;
    }

    private static LocalDate optionalDate(Map<String, String> data, String key, String label) {
        String text = data.get(key);

        if (text == null || text.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(text.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(label + " must be a date written like 2026-12-01.");
        }
    }

    private static boolean wasSaved(String wanted, String actual) {
        return wanted.isEmpty() || wanted.equals(actual);
    }

    private static boolean wasSaved(int wanted, int actual) {
        return wanted == 0 || wanted == actual;
    }

    private static boolean wasSaved(LocalDate wanted, LocalDate actual) {
        return wanted == null || wanted.equals(actual);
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
