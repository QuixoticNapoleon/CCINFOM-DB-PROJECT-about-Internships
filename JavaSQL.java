/***************************************************************************************************
 * README or something
 * ---> ALL of the methods are "static", so if you can't use them in the other files,
 *      just remove the "static" for each of the methods.
 * ---> Record "getter" methods also require a list containing its column names as String
 *      variables. It acts as the {column_name/s} in "SELECT {column_name/s}" SQL statements.
 *      You can use the "items" arrays from this class since it's been set to public, but if 
 *      not (maybe since it's all set to static), just copy paste them into the controller / 
 *      view java files, or remove "static" for these too.
 * ---> For passing parameters into record method calls:
 *          + (int) : Input "0" if you want to select all / have nothing to specify.
 *                    Ensure you pass values without any trailing zeroes (eg. "10" NOT "0010").
 *          + (String) : Input "" or (null) if you want to select all / have nothing to specify.
 *          + (LocalDate) : Input "" or (null) if you want to select all / have nothing to specify.
 *                          To parse values into (LocalDate), you can use:
 *                              - LocalDate.parse("{yyyy-MM-dd}") for (String); or
 *                              - LocalDate.of(yyyy, MM, dd) for (int)
 * ---> ERROR statements will print on terminal, so just use those for reference when debugging
 *      (except for specialized View methods).
 **************************************************************************************************/

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


/**
 * Unpaid Internship JavaSQL Program.
 * @author Benjamin Herbert Co
 * @author Kristine Claire Gan
 * @author Marco Macasaet
 * @author Yvan Sacramento
 */
public class JavaSQL{
    /**
     * Constructs a new JavaSQL (aka. Model) instance.
     */
    public JavaSQL(){
    }
    // Connection string
    private static final String URL = "jdbc:mysql://localhost:3306/unpaid_internship";
    private static final String USER = "root";
    private static final String PASSWORD = "Z4nk4Th3Gr33n3stG04t!!"; // Add password for MySQL/Postgres
    
    // Static string arrays for running "get" methods 
    // across different methods in the JavaSQL class:
    /**
     * Student record column names.
     */
    public static String itemsS[] =   {"student_id", "student_name", "degree_program_id", "age", "location", "university", "year_level"};
    /**
     * Academic degree program record column names.
     */
    public static String itemsAD[] =  {"degree_program_id", "degree_program_name", "field_id"};
    /**
     * Field of work record column names.
     */
    public static String itemsF[] =   {"field_id", "field_name", "category"};
    /**
     * Internship program record column names.
     */
    public static String itemsIP[] =  {"internship_program_id", "program_name", "field_id", "branch_id", "internship_start_date", "internship_end_date","application_start_date", "application_end_date", "required_year_level", "program_status"};
    /**
     * Internship branch record column names.
     */
    public static String itemsIB[] = {"branch_id", "branch_name", "location"};
    
    public static Connection conn = null;

    /**
     * Method that must be run first to establish a connection with the database.
     */
    public static void connectDB(){
        try{
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connection successfully established!");
        } catch (SQLException ex){
            // System.getLogger(JavaSQL.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            System.out.println("Unsuccessful Connection. Please try again.");
            System.out.println("--> Kindly recheck the USER and PASSWORD inputted in the program \n    to ensure it matches with that of your local Database-ish.\n");
        }
    }

    /**
     * Method that must be run last to close the established connection with the database.
     */
    public static void closeDB(){
        try{
            JavaSQL.conn.close();
            System.out.println("Finished running main. Closed DB connection successfully.\n");
        } catch (SQLException ex){
            System.out.println("ERROR encountered in closing DB connection.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Main method (currently for testing purposes).
     * @param args CMD Line Arguments
     
    public static void main(String[] args) {
        System.out.println("Starting DB Connection...");
        connectDB();

        /* VIEW ACADEMIC DEGREE PROGRAMS 
        List<AcademicDegreeProgram> ad = getAcademicDegreeProgramRecord(itemsAD, 0, "", 0);
        for(AcademicDegreeProgram a : ad){
            System.out.println(a.getDegreeProgramID() + ", " + a.getDegreeProgramName());
        }
        System.out.println("----------------");

        /* VIEW STUDENTS
        List<Student> st = getStudentRecord(itemsS, 0, "", 0, 0, "", "", 0);
        for(Student s : st){
            System.out.println(s.getStudentID() + ", " + s.getStudentName());
        }
        System.out.println("----------------");

        /* VIEW FIELDS OF WORK
        List<FieldOfWork> f = getFieldOfWorkRecord(itemsF, 0, "", "");
        for(FieldOfWork fs : f){
            System.out.println(fs.getFieldID() + ", " + fs.getFieldName() + ", " + fs.getCategory());
        }
        System.out.println("----------------");

        /* VIEW INTERNSHIP PROGRAMS 
            // addInternshipProgramRecord(
            //     "Walter White Apprentice Internship", 6, 5,
            //     LocalDate.parse("2027-10-31"), LocalDate.parse("2027-12-01"),
            //     LocalDate.parse("2027-03-29"), LocalDate.parse("2027-05-31"), 0);
            // updInternshipProgramRecord(
            //     11, "", 0, 0, null, null, null, null, 0,
            //     0, "", 0, 0, null, null, null, null, 3);
        List<InternshipProgram> ip = getInternshipProgramRecord(itemsIP, 0, "", 0, 0, null, null, null, null, 0, "");
        for(InternshipProgram p : ip){
            System.out.println(p.getProgramID() + ", " + p.getProgramName() + ", " + p.getStatus());
        }
        System.out.println("----------------");

        /* VIEW INTERNSHIP BRANCHES
        List<InternshipBranch> ib = getInternshipBranchRecord(itemsIB, 0,"",""); //Selects ALL from internship branch records
        for(InternshipBranch b : ib){
            System.out.println(b.getBranchID() + ", " + b.getBranchName() + ", " + b.getLocation());
        }
        System.out.println("----------------");

        /* VIEW REPORT #1 : AVAILABLE INTERNSHIP RECOMMENDATIONS 
        LocalDate date1 = LocalDate.of(2026, 12, 01);
        // IMPORTANT NOTE: When passing <int> param, make sure to
        //                 input whole number without the '00'!
        List<InternshipProgram> airr = getAvailInternRecoRep(date1, 10);
        for(InternshipProgram i : airr){
            System.out.println(i.getProgramID() + ", " + i.getProgramName());
        }
        System.out.println("----------------");

        /* VIEW REPORT #2 : INTERNSHIP PROGRAM PERIODS
        LocalDate date2 = LocalDate.of(2027, 2, 10);
        List <SecondStoredProcedure> ippr = getInternProgPeriodRep(date2);
        for(SecondStoredProcedure i : ippr){
            System.out.println(i.getFieldName() + ", " + i.getBranchName() + " ---> " + i.getCountPrograms());
        }
        System.out.println("----------------");

        // Close DB connection
        try{
            conn.close();
            System.out.println("Finished running main. Closed DB connection successfully.\n");
        } catch (SQLException ex){
            System.out.println("ERROR encountered in closing DB connection.");
            System.out.println(ex.getMessage());
        }
    } 
    */
    /**
     * Gets record of students based on parameters.
     * @param items Items to be selected from record
     * @param student_id Unique ID of student
     * @param student_name Name of student
     * @param degree_program_id ID of academic degree program
     * @param age Student's current age
     * @param location Student location / city address
     * @param university Student's current university
     * @param year_level Student's current year level
     * @return List of selected student (as corresponding java objects)
     */
    public static List<Student> getStudentRecord(String items[],
    int student_id, String student_name, int degree_program_id, int age,
    String location, String university, int year_level){
        StringBuilder query = new StringBuilder();  // Var for holding string of SQL query statement
        List<Object> params = new ArrayList<>();    // List that contains available, non-blank conditions for WHERE statements
        List<Student> students = new ArrayList<>();

        // Append query command (in this method, it is SELECT)
        query.append(" SELECT ");

        // Append columns to be selected and displayed in query
        for(String item : items){
            query.append(item);
            if(item.compareTo(items[items.length-1])==0)
                break;
            query.append(", ");
        }
        // Append name of table and WHERE clause ("0=0" to allow for future AND statements)
        query.append(" FROM student_records WHERE 0=0 ");

        // Append conditions / params to query that have actual values inputted (ie. not null and not empty)
        if(student_id!=0){
            query.append(" AND student_id = ? ");
            params.add(student_id);
        }
        if(student_name!=null && !student_name.isBlank()){
            query.append(" AND student_name = ?");
            params.add(student_name.trim());
        }
        if(degree_program_id!=0){
            query.append(" AND degree_program_id = ? ");
            params.add(degree_program_id);
        }
        if(age!=0){
            query.append(" AND age = ? ");
            params.add(age);
        }
        if(location!=null && !location.isBlank()){
            query.append(" AND location = ?");
            params.add(location.trim());
        }
        if(university!=null && !university.isBlank()){
            query.append(" AND university = ?");
            params.add(university.trim());
        }
        if(year_level!=0){
            query.append(" AND year_level = ? ");
            params.add(year_level);
        }

        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            //For fetching multiple records; retrieve data only (ie. SELECT)
            ResultSet rs;
            rs = stmt.executeQuery();

            // For printing out inputted values in cmd
            while(rs.next()){
                int sID = rs.getInt("student_id");
                String sName = rs.getString("student_name");
                int dID = rs.getInt("degree_program_id");
                int a = rs.getInt("age");
                String l = rs.getString("location");
                String u = rs.getString("university");
                int yL = rs.getInt("year_level");
                students.add(new Student(sID, sName, dID, a, l, u, yL));
            }
            rs.close();
            stmt.close();

        } catch(SQLException ex){
            System.out.println("ERROR! encountered in getting student record.");
            System.out.println(ex.getMessage());
        }
        return students;
    }

    /**
     * Inserts a new student tuple.
     * @param student_name Name of student
     * @param degree_program_id ID of academic degree program
     * @param age Student's current age
     * @param location Student location / city address
     * @param university Student's current university
     * @param year_level Student's current year level
     */
    public static void addStudentRecord(String student_name, int degree_program_id, int age,
    String location, String university, int year_level){
        StringBuilder query = new StringBuilder();
        query.append(" INSERT INTO student_records  ");
        query.append(" (student_name, degree_program_id, age, location, university, year_level) ");
        query.append(" VALUES (?, ?, ?, ?, ?, ?) ");

        // Check if "NOT NULL" parameters are empty or null; end method call if so
        if(student_name.isEmpty() || student_name==null || age!=0){
            System.out.println("ERROR! Insufficient parameters were passed. Exiting add operation.");
            return;
        }
        
        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());
            stmt.setString(1, student_name);
            stmt.setInt(2, degree_program_id);
            stmt.setInt(3, age);
            stmt.setString(4, location);
            stmt.setString(5, university);
            stmt.setInt(6, year_level);

            int rowsAffected = stmt.executeUpdate();
            System.out.println("INSERT operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();

        }catch(SQLException ex){
            System.out.println("ERROR encountered in adding student record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Deletes a student record based on parameters.
     * @param student_id Unique ID of student
     * @param student_name Name of student
     * @param degree_program_id ID of academic degree program
     * @param age Student's current age
     * @param location Student location / city address
     * @param university Student's current university
     * @param year_level Student's current year level
     */
    public static void delStudentRecord(int student_id, String student_name, int degree_program_id,
    int age, String location, String university, int year_level){
        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" DELETE FROM student_records WHERE 0=0");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(student_id!=0){
            query.append(" AND student_id = ? ");
            params.add(student_id);
        }
        if(student_name!=null && !student_name.isBlank()){
            query.append(" AND student_name = ?");
            params.add(student_name.trim());
        }
        if(degree_program_id!=0){
            query.append(" AND degree_program_id = ? ");
            params.add(degree_program_id);
        }
        if(age!=0){
            query.append(" AND age = ? ");
            params.add(age);
        }
        if(location!=null && !location.isBlank()){
            query.append(" AND location = ?");
            params.add(location.trim());
        }
        if(university!=null && !university.isBlank()){
            query.append(" AND university = ?");
            params.add(university.trim());
        }
        if(year_level!=0){
            query.append(" AND year_level = ? ");
            params.add(year_level);
        }

        // Check if parameters are empty; end method call if so
        if(params.isEmpty()){
            System.out.println("ERROR! No proper parameters were passed. Exiting delete operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareStatement(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            int rowsAffected = stmt.executeUpdate();
            System.out.println("DELETE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in deleting student record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Updates an already-existing student tuple.
     * @param old_student_id Unique ID of student to be used in selecting the tuple to update
     * @param old_student_name Name of student to be used in selecting the tuple to update
     * @param old_degree_program_id ID of academic degree program to be used in selecting the tuple to update
     * @param old_age Student's current age to be used in selecting the tuple to update
     * @param old_location Student location / city address to be used in selecting the tuple to update
     * @param old_university Student's current university to be used in selecting the tuple to update
     * @param old_year_level Student's current year level to be used in selecting the tuple to update
     * @param new_student_id Unique ID of student to be set to the selected tuple
     * @param new_student_name Name of student to be set to the selected tuple
     * @param new_degree_program_id ID of academic degree program to be set to the selected tuple
     * @param new_age Student's current age to be set to the selected tuple
     * @param new_location Student location / city address to be set to the selected tuple
     * @param new_university Student's current university to be set to the selected tuple
     * @param new_year_level Student's current year level to be set to the selected tuple
     */
    public static void updStudentRecord(
    int     old_student_id, String old_student_name, int old_degree_program_id, int old_age,
    String  old_location,   String old_university,   int old_year_level,
    int     new_student_id, String new_student_name, int new_degree_program_id, int new_age,
    String  new_location,   String new_university,   int new_year_level){

        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" UPDATE student_records SET student_id = student_id ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(new_student_id!=0){
            query.append(", student_id = ? ");
            params.add(new_student_id);
        }
        if(new_student_name!=null && !new_student_name.isBlank()){
            query.append(", student_name = ?");
            params.add(new_student_name.trim());
        }
        if(new_degree_program_id!=0){
            query.append(", degree_program_id = ? ");
            params.add(new_degree_program_id);
        }
        if(new_age!=0){
            query.append(", age = ? ");
            params.add(new_age);
        }
        if(new_location!=null && !new_location.isBlank()){
            query.append(", location = ?");
            params.add(new_location.trim());
        }
        if(new_university!=null && !new_university.isBlank()){
            query.append(", university = ?");
            params.add(new_university.trim());
        }
        if(new_year_level!=0){
            query.append(", year_level = ? ");
            params.add(new_year_level);
        }
        query.append(" WHERE 0=0 ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(old_student_id!=0){
            query.append(" AND student_id = ? ");
            params.add(old_student_id);
        }
        if(old_student_name!=null && !old_student_name.isBlank()){
            query.append(" AND student_name = ?");
            params.add(old_student_name.trim());
        }
        if(old_degree_program_id!=0){
            query.append(" AND degree_program_id = ? ");
            params.add(old_degree_program_id);
        }
        if(old_age!=0){
            query.append(" AND age = ? ");
            params.add(old_age);
        }
        if(old_location!=null && !old_location.isBlank()){
            query.append(" AND location = ?");
            params.add(old_location.trim());
        }
        if(old_university!=null && !old_university.isBlank()){
            query.append(" AND university = ?");
            params.add(old_university.trim());
        }
        if(old_year_level!=0){
            query.append(" AND year_level = ? ");
            params.add(old_year_level);
        }

        // Check if parameters are empty; end method call if so
        if(params.isEmpty()){
            System.out.println("ERROR! No proper parameters were passed. Exiting update operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            
            int rowsAffected = stmt.executeUpdate();
            System.out.println("UPDATE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in updating student record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * View students based on their university.
     * @param uni University name that the student list will be based on
     * @return List of student sharing the same university
     */
    public static List<Student> sViewSameUni(String uni){
        List<Student> temp = getStudentRecord(
            itemsS, 0, "", 0, 0, "", "", 0);
        List<Student> students = new ArrayList<>();
        for(Student s : temp){
            if(s.getUniversity().equalsIgnoreCase(uni))
                students.add(s);
        }
        return students;
    }

    /**
     * View students based on their academic degree program.
     * @param degree_id Degree ID that the student list will be based on
     * @return List of student sharing the same degree ID
     */
    public static List<Student> sViewSameDeg(int degree_id){
        List<Student> temp = getStudentRecord(
            itemsS, 0, "", 0, 0, "", "", 0);
        List<Student> students = new ArrayList<>();
        for(Student s : temp){
            if(s.getDegreeProgramID()==degree_id)
                students.add(s);
        }
        return students;
    }

    /**
     * Gets record of academic degree programs based on parameters.
     * @param items Items to be selected from record
     * @param degree_program_id Unique ID of academic degree program
     * @param degree_program_name Name of academic degree program
     * @param field_id ID of field of work
     * @return List of selected academic degree program (as corresponding java objects)
     */
    public static List<AcademicDegreeProgram> getAcademicDegreeProgramRecord(
    String items[], int degree_program_id, String degree_program_name, int field_id){
        StringBuilder query = new StringBuilder();  // Var for holding string of SQL query statement
        List<Object> params = new ArrayList<>();    // List that contains available, non-blank conditions for WHERE statements
        List<AcademicDegreeProgram> degrees = new ArrayList<>();

        // Append query command (in this method, it is SELECT)
        query.append(" SELECT ");

        // Append columns to be selected and displayed in query
        for(String item : items){
            query.append(item);
            if(item.compareTo(items[items.length-1])==0)
                break;
            query.append(", ");
        }
        // Append name of table and WHERE clause ("0=0" to allow for future AND statements)
        query.append(" FROM academic_degree_program_records WHERE 0=0 ");

        // Append conditions / params to query that have actual values inputted (ie. not null and not empty)
        if(degree_program_id!=0){
            query.append(" AND degree_program_id = ? ");
            params.add(degree_program_id);
        }
        if(degree_program_name!=null && !degree_program_name.isBlank()){
            query.append(" AND degree_program_name = ?");
            params.add(degree_program_name.trim());
        }
        if(field_id!=0){
            query.append(" AND field_id = ? ");
            params.add(field_id);
        }

        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            //For fetching multiple records; retrieve data only (ie. SELECT)
            ResultSet rs;
            rs = stmt.executeQuery();

            // For printing out inputted values in cmd
            while(rs.next()){
                int dID = rs.getInt("degree_program_id");
                String dName = rs.getString("degree_program_name");
                int fID = rs.getInt("field_id");
                degrees.add(new AcademicDegreeProgram(dID, dName, fID));
            }

            rs.close();
            stmt.close();

        } catch(SQLException ex){
            System.out.println("ERROR! encountered in getting academic degree program record.");
            System.out.println(ex.getMessage());
        }
        return degrees;
    }

    /**
     * Inserts a new academic degree program tuple.
     * @param degree_program_name Name of academic degree program
     * @param field_id ID of field of work
     */
    public static void addAcademicDegreeRecord(String degree_program_name, int field_id){
        StringBuilder query = new StringBuilder();
        query.append(" INSERT INTO academic_degree_program_records  ");
        query.append(" (degree_program_name, field_id) ");
        query.append(" VALUES (?, ?) ");

        // Check if "NOT NULL" parameters are empty or null; end method call if so
        if(degree_program_name.isEmpty() || degree_program_name==null){
            System.out.println("ERROR! Insufficient parameters were passed. Exiting add operation.");
            return;
        }
        
        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());
            stmt.setString(1, degree_program_name);
            stmt.setInt(2, field_id);

            int rowsAffected = stmt.executeUpdate();
            System.out.println("INSERT operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();

        }catch(SQLException ex){
            System.out.println("ERROR encountered in adding academic degree program record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Deletes an academic degree program record based on parameters.
     * @param degree_program_id Unique ID of academic degree program
     * @param degree_program_name Name of academic degree program
     * @param field_id ID of field of work
     */
    public static void delAcademicDegreeProgramRecord(
    int degree_program_id, String degree_program_name, int field_id){
        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" DELETE FROM academic_degree_program_records WHERE 0=0");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(degree_program_id!=0){
            query.append(" AND degree_program_id = ? ");
            params.add(degree_program_id);
        }
        if(degree_program_name!=null && !degree_program_name.isBlank()){
            query.append(" AND degree_program_name = ?");
            params.add(degree_program_name.trim());
        }
        if(field_id!=0){
            query.append(" AND field_id = ? ");
            params.add(field_id);
        }

        // Check if parameters are empty; end method call if so
        if(params.isEmpty()){
            System.out.println("ERROR! No proper parameters were passed. Exiting delete operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareStatement(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            int rowsAffected = stmt.executeUpdate();
            System.out.println("DELETE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in deleting academic degree program record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Updates an already-existing academic degree program tuple.
     * @param old_degree_id ID of academic degree program to be used in selecting the tuple to update
     * @param old_degree_name Academic degree program name to be used in selecting the tuple to update
     * @param old_field_id ID of field of work to be used in selecting the tuple to update
     * @param new_degree_id ID of academic degree program to be set to the selected tuple
     * @param new_degree_name Academic degree program name to be set to the selected tuple
     * @param new_field_id ID of field of work to be set to the selected tuple
     */
    public static void updAcademicDegreeProgramRecord(
    int old_degree_id, String old_degree_name, int old_field_id,
    int new_degree_id, String new_degree_name, int new_field_id){

        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" UPDATE academic_degree_program_records SET field_id = field_id ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(new_degree_id!=0){
            query.append(", degree_program_id = ? ");
            params.add(new_degree_id);
        }
        if(new_degree_name!=null && !new_degree_name.isBlank()){
            query.append(", degree_program_name = ?");
            params.add(new_degree_name.trim());
        }
        if(new_field_id!=0){
            query.append(", field_id = ? ");
            params.add(new_field_id);
        }
        query.append(" WHERE 0=0 ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(old_degree_id!=0){
            query.append(" AND degree_program_id = ? ");
            params.add(old_degree_id);
        }
        if(old_degree_name!=null && !old_degree_name.isBlank()){
            query.append(" AND degree_program_name = ?");
            params.add(old_degree_name.trim());
        }
        if(old_field_id!=0){
            query.append(" AND field_id = ? ");
            params.add(old_field_id);
        }

        // Check if parameters are empty; end method call if so
        if(params.isEmpty()){
            System.out.println("ERROR! No proper parameters were passed. Exiting update operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            
            int rowsAffected = stmt.executeUpdate();
            System.out.println("UPDATE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in updating academic degree program record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Views academic degree programs based on their field ID.
     * @param field_id Field of work that the academic degree program list will be based on
     * @return List of academic degree programs sharing the same field of work
     */
    public static List<AcademicDegreeProgram> adViewSameField(int field_id){
        List <AcademicDegreeProgram> temp = getAcademicDegreeProgramRecord(
            itemsAD, 0, "", 0);
        List <AcademicDegreeProgram> degrees = new ArrayList<>();
        for(AcademicDegreeProgram a : temp){
            if(a.getFieldID()==field_id)
                degrees.add(a);
        }
        return degrees;
    }

    /**
     * Gets record of fields of work based on parameters.
     * @param items Items to be selected from record
     * @param field_id Unique ID of field of work
     * @param field_name Name of field of work
     * @param category Category of field of work
     * @return List of selected field of work (as corresponding java objects)
     */
    public static List<FieldOfWork> getFieldOfWorkRecord(String items[], int field_id, String field_name, String category){
        StringBuilder query = new StringBuilder();  // Var for holding string of SQL query statement
        List<Object> params = new ArrayList<>();    // List that contains available, non-blank conditions for WHERE statements
        List<FieldOfWork> fields = new ArrayList<>();

        // Append query command (in this method, it is SELECT)
        query.append(" SELECT ");

        // Append columns to be selected and displayed in query
        for(String item : items){
            query.append(item);
            if(item.compareTo(items[items.length-1])==0)
                break;
            query.append(", ");
        }
        // Append name of table and WHERE clause ("0=0" to allow for future AND statements)
        query.append(" FROM field_of_work_records WHERE 0=0 ");

        // Append conditions / params to query that have actual values inputted (ie. not null and not empty)
        if(field_id!=0){
            query.append(" AND field_id = ? ");
            params.add(field_id);
        }
        if(field_name!=null && !field_name.isBlank()){
            query.append(" AND field_name = ? ");
            params.add(field_name.trim());
        }
        if(category!=null && !category.isBlank()){
            query.append(" AND category = ? ");
            params.add(category.trim());
        }

        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            //For fetching multiple records; retrieve data only (ie. SELECT)
            ResultSet rs;
            rs = stmt.executeQuery();

            // For printing out inputted values in cmd
            while(rs.next()){
                int ID = rs.getInt("field_id");
                String NAME = rs.getString("field_name");
                String CATEGORY = rs.getString("category");
                fields.add(new FieldOfWork(ID, NAME, CATEGORY));
            }
            rs.close();
            stmt.close();

        } catch(SQLException ex){
            System.out.println("ERROR! encountered in getting field of work record.");
            System.out.println(ex.getMessage());
        }
        return fields;
    }

    /**
     * Inserts a new field of work tuple.
     * @param field_name Name of field of work
     * @param category Category of field of work
     */
    public static void addFieldOfWorkRecord(String field_name, String category){
        StringBuilder query = new StringBuilder();
        query.append(" INSERT INTO field_of_work_records (field_name, category) VALUES (?, ?)");
        
        // Check if "NOT NULL" parameters are empty or null; end method call if so
        if(field_name.isEmpty() || field_name==null || category.isEmpty() || category==null){
            System.out.println("ERROR! Insufficient parameters were passed. Exiting add operation.");
            return;
        }
        
        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());
            stmt.setString(1, field_name);
            stmt.setString(2, category);

            int rowsAffected = stmt.executeUpdate();
            System.out.println("INSERT operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();

        }catch(SQLException ex){
            System.out.println("ERROR encountered in adding field of work record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Deletes a field of work record based on parameters.
     * @param field_id Unique ID of field of work
     * @param field_name Name of field of work
     * @param category Category of field of work
     */
    public static void delFieldOfWorkRecord(int field_id, String field_name, String category){
        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" DELETE FROM field_of_work_records WHERE 0=0");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(field_id!=0){
            query.append(" AND field_id = ? ");
            params.add(field_id);
        }
        if(field_name!=null && !field_name.isBlank()){
            query.append(" AND field_name = ?");
            params.add(field_name.trim());
        }
        if(category!=null && !category.isBlank()){
            query.append(" AND category = ?");
            params.add(category.trim());
        }

        // Check if parameters are empty; end method call if so
        if(params.isEmpty()){
            System.out.println("ERROR! No proper parameters were passed. Exiting delete operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareStatement(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            int rowsAffected = stmt.executeUpdate();
            System.out.println("DELETE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in deleting field of work record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Updates an already-existing field of work tuple.
     * @param old_field_id ID of field of work to be used in selecting the tuple to update
     * @param old_field_name Field of work name to be used in selecting the tuple to update
     * @param old_category Category of field of work to be used in selecting the tuple to update
     * @param new_field_id ID of field of work to be used in selecting the tuple to update
     * @param new_field_name Field of work name to be set to the selected tuple
     * @param new_category Category of field of work to be set to the selected tuple
     */
    public static void updFieldOfWorkRecord(int old_field_id, String old_field_name, 
    String old_category, int new_field_id, String new_field_name, String new_category){

        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" UPDATE field_of_work_records SET field_id = field_id ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(new_field_id!=0){
            query.append(", field_id = ? ");
            params.add(new_field_id);
        }
        if(new_field_name!=null && !new_field_name.isBlank()){
            query.append(", field_name = ?");
            params.add(new_field_name.trim());
        }
        if(new_category!=null && !new_category.isBlank()){
            query.append(", category = ?");
            params.add(new_category.trim());
        }
        query.append(" WHERE 0=0 ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(old_field_id!=0){
            query.append(" AND field_id = ? ");
            params.add(old_field_id);
        }
        if(old_field_name!=null && !old_field_name.isBlank()){
            query.append(" AND field_name = ?");
            params.add(old_field_name.trim());
        }
        if(old_category!=null && !old_category.isBlank()){
            query.append(" AND category = ?");
            params.add(old_category.trim());
        }

        // Check if parameters are empty; end method call if so
        if(params.isEmpty()){
            System.out.println("ERROR! No proper parameters were passed. Exiting update operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            
            int rowsAffected = stmt.executeUpdate();
            System.out.println("UPDATE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in updating field of work record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Gets record of internship programs based on parameters.
     * @param items Items to be selected from record
     * @param internship_program_id Unique ID of internship program
     * @param program_name Name of internship program
     * @param field_id ID of field of work
     * @param branch_id ID of internship branch
     * @param internship_start_date Start date of internship
     * @param internship_end_date End date of internship
     * @param application_start_date Start date of application period
     * @param application_end_date End date of application period
     * @param required_year_level Minimum year level to apply
     * @param program_status Either 'ACTIVE' or 'INACTIVE'
     * @return List of selected internship program (as corresponding java objects)
     */
    public static List<InternshipProgram> getInternshipProgramRecord(
    String      items[],                int         internship_program_id,
    String      program_name,           int         field_id,
    int         branch_id,              LocalDate   internship_start_date,
    LocalDate   internship_end_date,    LocalDate   application_start_date,
    LocalDate   application_end_date,   int         required_year_level,
    String      program_status
    ){
        StringBuilder query = new StringBuilder();  // Var for holding string of SQL query statement
        List<Object> params = new ArrayList<>();    // List that contains available, non-blank conditions for WHERE statements
        List<InternshipProgram> internships = new ArrayList<>();

        // Append query command (in this method, it is SELECT)
        query.append(" SELECT ");

        // Append columns to be selected and displayed in query
        for(String item : items){
            query.append(item);
            if(item.compareTo(items[items.length-1])==0)
                break;
            query.append(", ");
        }
        // Append name of table and WHERE clause ("0=0" to allow for future AND statements)
        query.append(" FROM internship_program_records WHERE 0=0 ");

        // Append conditions / params to query that have actual values inputted (ie. not null and not empty)
        if(internship_program_id!=0){
            query.append(" AND internship_program_id = ? ");
            params.add(internship_program_id);
        }
        if(program_name!=null && !program_name.isBlank()){
            query.append(" AND program_name = ?");
            params.add(program_name.trim());
        }
        if(field_id!=0){
            query.append(" AND field_id = ? ");
            params.add(field_id);
        }
        if(branch_id!=0){
            query.append(" AND branch_id = ? ");
            params.add(branch_id);
        }
        if(internship_start_date!=null){
            query.append(" AND internship_start_date = ? ");
            params.add(internship_start_date);
        }
        if(internship_end_date!=null){
            query.append(" AND internship_end_date = ? ");
            params.add(internship_end_date);
        }
        if(application_start_date!=null){
            query.append(" AND application_start_date = ? ");
            params.add(application_start_date);
        }
        if(application_end_date!=null){
            query.append(" AND application_end_date = ? ");
            params.add(application_end_date);
        }
        if(required_year_level!=0){
            query.append("AND required_year_level = ? ");
            params.add(required_year_level);
        }
        if(program_status!=null && !program_status.isBlank()){
            query.append(" AND program_status = ? ");
            params.add(program_status.trim());
        }

        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            //For fetching multiple records; retrieve data only (ie. SELECT)
            ResultSet rs;
            rs = stmt.executeQuery();

            // For printing out inputted values in cmd
            while(rs.next()){
                int programID = rs.getInt("internship_program_id");
                String programName = rs.getString("program_name");
                int fieldID = rs.getInt("field_id");
                int branchID = rs.getInt("branch_id");
                LocalDate iSD = rs.getObject("internship_start_date", LocalDate.class);
                LocalDate iED = rs.getObject("internship_end_date", LocalDate.class);
                LocalDate aSD = rs.getObject("application_start_date", LocalDate.class);
                LocalDate aED = rs.getObject("application_end_date", LocalDate.class);
                int rYL = rs.getInt("required_year_level");
                String status = rs.getString("program_status");
                internships.add(new InternshipProgram(
                    programID, programName, fieldID, branchID,
                    iSD, iED, aSD, aED, rYL, status
                ));
            }

            rs.close();
            stmt.close();

        } catch(SQLException ex){
            System.out.println("ERROR! encountered in getting internship program record.");
            System.out.println(ex.getMessage());
        }
        return internships;
    }

    /**
     * Inserts a new internship program tuple.
     * @param program_name Name of internship program
     * @param field_id ID of field of work
     * @param branch_id ID of internship branch
     * @param internship_start_date Start date of internship
     * @param internship_end_date End date of internship
     * @param application_start_date Start date of application period
     * @param application_end_date End date of application period
     * @param required_year_level Minimum year level to apply
     */
    public static void addInternshipProgramRecord(
    String      program_name,           int         field_id,
    int         branch_id,              LocalDate   internship_start_date,
    LocalDate   internship_end_date,    LocalDate   application_start_date,
    LocalDate   application_end_date,   int         required_year_level
    ){
        StringBuilder query = new StringBuilder();
        query.append(" INSERT INTO internship_program_records ");
        query.append(" (program_name, field_id, branch_id, ");
        query.append(" internship_start_date, internship_end_date, ");
        query.append(" application_start_date, application_end_date, ");
        query.append(" required_year_level)");
        query.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?) ");
        
        // Check if "NOT NULL" (with no default val) parameters are empty or null; end method call if so
        if(internship_start_date==null || internship_end_date==null
        || application_start_date==null || application_end_date==null){
            System.out.println("ERROR! Insufficient parameters were passed. Exiting add operation.");
            return;
        }
        
        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());
            stmt.setString(1, program_name);
            stmt.setInt(2, field_id);
            stmt.setInt(3, branch_id);
            stmt.setDate(4, java.sql.Date.valueOf(internship_start_date));
            stmt.setDate(5, java.sql.Date.valueOf(internship_end_date));
            stmt.setDate(6, java.sql.Date.valueOf(application_start_date));
            stmt.setDate(7, java.sql.Date.valueOf(application_end_date));
            stmt.setInt(8, required_year_level);

            int rowsAffected = stmt.executeUpdate();
            System.out.println("INSERT operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();

        }catch(SQLException ex){
            System.out.println("ERROR encountered in adding internship program record.");
            System.out.println(ex.getMessage());
        }

        // Call method to update all program status
        ipUpdStatus();
    }

    /**
     * Deletes an internship program record based on parameters.
     * @param internship_program_id Unique ID of internship program
     * @param program_name Name of internship program
     * @param field_id ID of field of work
     * @param branch_id ID of internship branch
     * @param internship_start_date Start date of internship
     * @param internship_end_date End date of internship
     * @param application_start_date Start date of application period
     * @param application_end_date End date of application period
     * @param required_year_level Minimum year level to apply
     * @param program_status Either 'ACTIVE' or 'INACTIVE'
     */
    public static void delInternshipProgramRecord(
    int         internship_program_id,  String      program_name,
    int         field_id,               int         branch_id,
    LocalDate   internship_start_date,  LocalDate   internship_end_date,
    LocalDate   application_start_date, LocalDate   application_end_date,
    int         required_year_level,    String      program_status
    ){StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" DELETE FROM internship_program_records WHERE 0=0");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(internship_program_id!=0){
            query.append(" AND internship_program_id = ? ");
            params.add(internship_program_id);
        }
        if(program_name!=null && !program_name.isBlank()){
            query.append(" AND program_name = ?");
            params.add(program_name.trim());
        }
        if(field_id!=0){
            query.append(" AND field_id = ? ");
            params.add(field_id);
        }
        if(branch_id!=0){
            query.append(" AND branch_id = ? ");
            params.add(branch_id);
        }
        if(internship_start_date!=null){
            query.append(" AND internship_start_date = ? ");
            params.add(internship_start_date);
        }
        if(internship_end_date!=null){
            query.append(" AND internship_end_date = ? ");
            params.add(internship_end_date);
        }
        if(application_start_date!=null){
            query.append(" AND application_start_date = ? ");
            params.add(application_start_date);
        }
        if(application_end_date!=null){
            query.append(" AND application_end_date = ? ");
            params.add(application_end_date);
        }
        if(required_year_level!=0){
            query.append("AND required_year_level = ? ");
            params.add(required_year_level);
        }
        if(program_status!=null && !program_status.isBlank()){
            query.append(" AND program_status = ? ");
            params.add(program_status.trim());
        }

        // Check if parameters are empty; end method call if so
        if(params.isEmpty()){
            System.out.println("ERROR! No proper parameters were passed. Exiting delete operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareStatement(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            int rowsAffected = stmt.executeUpdate();
            System.out.println("DELETE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in deleting internship program record.");
            System.out.println(ex.getMessage());
        }
        // Call method to update all program status
        ipUpdStatus();
    }

    /**
     * Updates an already-existing field of work tuple.
     * @param old_internship_program_id Unique ID of internship program to be used in selecting the tuple to update
     * @param old_program_name Name of internship program to be used in selecting the tuple to update
     * @param old_field_id ID of field of work to be used in selecting the tuple to update
     * @param old_branch_id ID of internship branch to be used in selecting the tuple to update
     * @param old_internship_start_date Start date of internship to be used in selecting the tuple to update
     * @param old_internship_end_date End date of internship to be used in selecting the tuple to update
     * @param old_application_start_date Start date of application period to be used in selecting the tuple to update
     * @param old_application_end_date End date of application period to be used in selecting the tuple to update
     * @param old_required_year_level Minimum year level to apply to be used in selecting the tuple to update
     * @param new_internship_program_id Unique ID of internship program to be set to the selected tuple
     * @param new_program_name Name of internship program to be set to the selected tuple
     * @param new_field_id ID of field of work to be set to the selected tuple
     * @param new_branch_id ID of internship branch to be set to the selected tuple
     * @param new_internship_start_date Start date of internship to be set to the selected tuple
     * @param new_internship_end_date End date of internship to be set to the selected tuple
     * @param new_application_start_date Start date of application period to be set to the selected tuple
     * @param new_application_end_date End date of application period to be set to the selected tuple
     * @param new_required_year_level Minimum year level to apply to be set to the selected tuple
     */
    public static void updInternshipProgramRecord(
    int         old_internship_program_id,  String      old_program_name,
    int         old_field_id,               int         old_branch_id,
    LocalDate   old_internship_start_date,  LocalDate   old_internship_end_date,
    LocalDate   old_application_start_date, LocalDate   old_application_end_date,
    int         old_required_year_level,    int         new_internship_program_id,
    String      new_program_name,           int         new_field_id,
    int         new_branch_id,              LocalDate   new_internship_start_date,
    LocalDate   new_internship_end_date,    LocalDate   new_application_start_date,
    LocalDate   new_application_end_date,   int         new_required_year_level
    ){
        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" UPDATE internship_program_records SET branch_id = branch_id ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(new_internship_program_id != 0){
            query.append(", internship_program_id = ? ");
            params.add(new_internship_program_id);
        }
        if(new_program_name != null && !new_program_name.isBlank()){
            query.append(", program_name = ? ");
            params.add(new_program_name.trim());
        }
        if(new_field_id != 0){
            query.append(", field_id = ? ");
            params.add(new_field_id);
        }
        if(new_branch_id != 0){
            query.append(", branch_id = ? ");
            params.add(new_branch_id);
        }
        if(new_internship_start_date != null){
            query.append(", internship_start_date = ? ");
            params.add(new_internship_start_date);
        }
        if(new_internship_end_date != null){
            query.append(", internship_end_date = ? ");
            params.add(new_internship_end_date);
        }
        if(new_application_start_date != null){
            query.append(", application_start_date = ? ");
            params.add(new_application_start_date);
        }
        if(new_application_end_date != null){
            query.append(", application_end_date = ? ");
            params.add(new_application_end_date);
        }
        if(new_required_year_level != 0){
            query.append(", required_year_level = ? ");
            params.add(new_required_year_level);
        }

        // Guard against running an UPDATE with nothing to change
        if(params.isEmpty()){
            System.out.println("ERROR! No new values provided to update. Exiting update operation.");
            return;
        }

        int setParamCount = params.size();
        query.append(" WHERE 0=0 ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(old_internship_program_id != 0){
            query.append(" AND internship_program_id = ? ");
            params.add(old_internship_program_id);
        }
        if(old_program_name != null && !old_program_name.isBlank()){
            query.append(" AND program_name = ? ");
            params.add(old_program_name.trim());
        }
        if(old_field_id != 0){
            query.append(" AND field_id = ? ");
            params.add(old_field_id);
        }
        if(old_branch_id != 0){
            query.append(" AND branch_id = ? ");
            params.add(old_branch_id);
        }
        if(old_internship_start_date != null){
            query.append(" AND internship_start_date = ? ");
            params.add(old_internship_start_date);
        }
        if(old_internship_end_date != null){
            query.append(" AND internship_end_date = ? ");
            params.add(old_internship_end_date);
        }
        if(old_application_start_date != null){
            query.append(" AND application_start_date = ? ");
            params.add(old_application_start_date);
        }
        if(old_application_end_date != null){
            query.append(" AND application_end_date = ? ");
            params.add(old_application_end_date);
        }
        if(old_required_year_level != 0){
            query.append(" AND required_year_level = ? ");
            params.add(old_required_year_level);
        }

        if(params.size() == setParamCount){
            System.out.println("ERROR! No target condition provided. Exiting update operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareStatement(query.toString());

            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            
            int rowsAffected = stmt.executeUpdate();
            System.out.println("UPDATE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in updating internship program record.");
            System.out.println(ex.getMessage());
        }
        // Call method to update all program status
        ipUpdStatus();
    }

    /**
     * Update program status of all internship program objects.
     */
    public static void ipUpdStatus(){
        List<InternshipProgram> programs = getInternshipProgramRecord(
            itemsIP, 0, "", 0, 
            0, null, null, null, null, 0, ""
        );

        LocalDate now = LocalDate.now();
        for(InternshipProgram p : programs){

            StringBuilder query = new StringBuilder();
            List<Object> params = new ArrayList<>();
            query.append(" UPDATE internship_program_records SET ");
            query.append(" program_status = ? ");
            query.append(" WHERE internship_program_id = ? ");

            if(!p.getApStartDate().isAfter(now) &&
            !p.getApEndDate().isBefore(now)){
                params.add("ACTIVE");
            }else{
                params.add("INACTIVE");
            }

            params.add(p.getProgramID());
            try{
            PreparedStatement stmt = conn.prepareStatement(query.toString());
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            stmt.executeUpdate();
            System.out.println("UPDATE operation successfully executed for program #" + p.getProgramID() + ".");
            stmt.close();
            
            } catch(SQLException ex){
                System.out.println("ERROR encountered in updating internship program record #" + p.getProgramID() + "'s status.");
                System.out.println(ex.getMessage());
            }
        }
    }

    /**
     * Views internship programs based on their field ID.
     * @param field_id Field of work that the internship program list will be based on
     * @return List of internship programs sharing the same field of work
     */
    public static List<InternshipProgram> ipViewSameField(int field_id){
        List <InternshipProgram> temp = getInternshipProgramRecord(
            itemsIP, 0, "", 0, 0, null, null, null, null, 0, "");
        List <InternshipProgram> programs = new ArrayList<>();
        for(InternshipProgram ip : temp){
            if(ip.getFieldID()==field_id)
                programs.add(ip);
        }
        return programs;
    }

    public static List<FieldOfWork> fowViewSameCategory(String category){
        List <FieldOfWork> temp = getFieldOfWorkRecord(
            itemsF, 0, "", "");
        List <FieldOfWork> fields = new ArrayList<>();
        for(FieldOfWork f : temp){
            if(f.getCategory().equals(category))
                fields.add(f);
        }
        return fields;
    }

    /**
     * Gets record of internship branches based on parameters.
     * @param items Items to be selected from record
     * @param branch_id Unique ID of internship branch
     * @param branch_name Name of internship branch
     * @param location Name of location
     * @return List of selected internship branch (as corresponding java objects)
     */
    public static List<InternshipBranch> getInternshipBranchRecord(String items[], int branch_id, String branch_name, String location){
        StringBuilder query = new StringBuilder();  // Var for holding string of SQL query statement
        List<Object> params = new ArrayList<>();    // List that contains available, non-blank conditions for WHERE statements
        List<InternshipBranch> branches = new ArrayList<>(); // List of branch objects to be returned

        // Append query command (in this method, it is SELECT)
        query.append(" SELECT ");

        // Append columns to be selected and displayed in query
        for(String item : items){
            query.append(item);
            if(item.compareTo(items[items.length-1])==0)
                break;
            query.append(", ");
        }
        // Append name of table and WHERE clause ("0=0" to allow for future AND statements)
        query.append(" FROM internship_branch_records WHERE 0=0 ");

        // Append conditions / params to query that have actual values inputted (ie. not null and not empty)
        if(branch_id!=0){
            query.append(" AND branch_id = ? ");
            params.add(branch_id);
        }
        if(branch_name!=null && !branch_name.isBlank()){
            query.append(" AND branch_name = ?");
            params.add(branch_name.trim());
        }
        if(location!=null && !location.isBlank()){
            query.append(" AND location = ? ");
            params.add(location.trim());
        }

        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            //For fetching multiple records; retrieve data only (ie. SELECT)
            ResultSet rs;
            rs = stmt.executeQuery();

            // For printing out inputted values in cmd
            while(rs.next()){
                int ID = rs.getInt("branch_id");
                String NAME = rs.getString("branch_name");
                String LOCATION = rs.getString("location");
                branches.add(new InternshipBranch(ID, NAME, LOCATION));
            }

            rs.close();
            stmt.close();

        } catch(SQLException ex){
            System.out.println("ERROR! encountered in getting internship branch record.");
            System.out.println(ex.getMessage());
        }
        return branches;
    }

    /**
     * Inserts a new internship branch tuple.
     * @param branch_name Name of internship branch
     * @param location Name of location
     */
    public static void addInternshipBranchRecord(String branch_name, String location){
        StringBuilder query = new StringBuilder();
        query.append(" INSERT INTO internship_branch_records (branch_name, location) VALUES (?, ?)");
        
        // Check if "NOT NULL" parameters are empty or null; end method call if so
        if(branch_name.isEmpty() || branch_name==null
        || location.isEmpty() || location==null){
            System.out.println("ERROR! Insufficient parameters were passed. Exiting add operation.");
            return;
        }
        
        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());
            stmt.setString(1, branch_name);
            stmt.setString(2, location);

            int rowsAffected = stmt.executeUpdate();
            System.out.println("INSERT operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();

        }catch(SQLException ex){
            System.out.println("ERROR encountered in adding internship branch record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Deletes an internship branch record based on parameters.
     * @param branch_id Unique ID of internship branch
     * @param branch_name Name of internship branch
     * @param location Name of location
     */
    public static void delInternshipBranchRecord(int branch_id, String branch_name, String location){
        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" DELETE FROM internship_branch_records WHERE 0=0");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(branch_id!=0){
            query.append(" AND branch_id = ? ");
            params.add(branch_id);
        }
        if(branch_name!=null && !branch_name.isBlank()){
            query.append(" AND branch_name = ?");
            params.add(branch_name.trim());
        }
        if(location!=null && !location.isBlank()){
            query.append(" AND location = ? ");
            params.add(location.trim());
        }

        // Check if parameters are empty; end method call if so
        if(params.isEmpty()){
            System.out.println("ERROR! No proper parameters were passed. Exiting delete operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareStatement(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            int rowsAffected = stmt.executeUpdate();
            System.out.println("DELETE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in deleting internship branch record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Updates an already-existing internship branch tuple.
     * @param old_branch_id ID number to be used in selecting the tuple to update
     * @param old_branch_name Branch name to be used in selecting the tuple to update
     * @param old_location Location name to be used in selecting the tuple to update
     * @param new_branch_id ID number to be set to the selected tuple
     * @param new_branch_name Branch name to be set to the selected tuple
     * @param new_location Location name to be set to the selected tuple
     */
    public static void updInternshipBranchRecord(int old_branch_id, String old_branch_name, 
    String old_location, int new_branch_id, String new_branch_name, String new_location){

        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" UPDATE internship_branch_records SET branch_id = branch_id ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(new_branch_id!=0){
            query.append(", branch_id = ? ");
            params.add(new_branch_id);
        }
        if(new_branch_name!=null && !new_branch_name.isBlank()){
            query.append(", branch_name = ?");
            params.add(new_branch_name.trim());
        }
        if(new_location!=null && !new_location.isBlank()){
            query.append(", location = ? ");
            params.add(new_location.trim());
        }
        query.append(" WHERE 0=0 ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(old_branch_id!=0){
            query.append(" AND branch_id = ? ");
            params.add(old_branch_id);
        }
        if(old_branch_name!=null && !old_branch_name.isBlank()){
            query.append(" AND branch_name = ?");
            params.add(old_branch_name.trim());
        }
        if(old_location!=null && !old_location.isBlank()){
            query.append(" AND location = ? ");
            params.add(old_location.trim());
        }

        // Check if parameters are empty; end method call if so
        if(params.isEmpty()){
            System.out.println("ERROR! No proper parameters were passed. Exiting update operation.");
            return;
        }

        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());

            // Bind param values to the SQL statement
            for (int i = 0; i < params.size(); i++) {
                stmt.setObject(i + 1, params.get(i));
            }
            
            int rowsAffected = stmt.executeUpdate();
            System.out.println("UPDATE operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();
            
        } catch(SQLException ex){
            System.out.println("ERROR encountered in updating internship branch record.");
            System.out.println(ex.getMessage());
        }
    }

    /**
     * Views internship branches based on their location.
     * @param location Location that the internship branch list will be based on
     * @return List of internship branches sharing the same location
     */
    public static List<InternshipBranch> ibViewSameLocation(String location){
        List<InternshipBranch> temp = getInternshipBranchRecord(
            itemsIB, 0, "", "");
        List<InternshipBranch> branches = new ArrayList<>();
        for(InternshipBranch ib : temp){
            if(ib.getLocation().equalsIgnoreCase(location))
                branches.add(ib);
        }
        return branches;
    }

    /**
     * Runs the stored procedure for getting the available internship recommendations report.
     * The report returns the list of internships that a given student can apply for based on
     * (1) the application period, (2) the student's current course program, (3) the student's
     * current year level, and (4) the status of the internship program (ie. must be active)
     * @param ld Date to be passed into the stored procedure
     * @param student_id Student ID to be passed into the stored procedure
     * @return List of internship program objects based on the stored procedure (SELECT)
     */
    public static List<InternshipProgram> getAvailInternRecoRep(LocalDate ld, int student_id){
        List<InternshipProgram> internships = new ArrayList<>();
        String sql = "{CALL available_internship_recommendations_rep(?,?)}";

        try(CallableStatement cstmt = conn.prepareCall(sql)) {

            // Call SQL Stored Procedure based on given params (date and student ID)
            cstmt.setDate(1, java.sql.Date.valueOf(ld));
            cstmt.setInt(2, student_id);

            // Get tuple values and pass into internship program object
            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    int pID = rs.getInt("internship_program_id");
                    String name  =rs.getString("program_name");
                    int fID = rs.getInt("field_id");
                    int bID = rs.getInt("branch_id");
                    LocalDate iSD = rs.getObject("internship_start_date", LocalDate.class);
                    LocalDate iED = rs.getObject("internship_end_date", LocalDate.class);
                    LocalDate aSD = rs.getObject("application_start_date", LocalDate.class);
                    LocalDate aED = rs.getObject("application_end_date", LocalDate.class);
                    int rYL = rs.getInt("required_year_level");
                    String status = rs.getString("program_status");

                    internships.add(new InternshipProgram(
                        pID, name, fID, bID, iSD, iED, aSD, aED, rYL, status)
                    );
                }
            }
        } catch (SQLException ex){
            System.out.println("ERROR in calling STORED PROCEDURE 'available_internship_recommendations_rep'.");
            System.out.println(ex.getMessage());
        }
        return internships;
    }

    /**
     * Runs the stored procedure for getting the internship program period report.
     * The report returns the list of combined "field of work" and "internship branch"
     * records that (1) share the same field of work and the same internship branch, and (2)
     * occur during the selected month based on the given date (automatically parsed into
     * month in the mySQL stored procedure itself). It will also return the total number of
     * internship programs that share both of these attributes.
     * @param ld Date to be passed into the stored procedure
     * @return List of second stored procedure objects based on the stored procedure (SELECT)
     */
    public static List<SecondStoredProcedure> getInternProgPeriodRep(LocalDate ld){
        List<SecondStoredProcedure> fields_branches = new ArrayList<>();
        String sql = "{CALL internship_program_period_rep(?)}";

        try(CallableStatement cstmt = conn.prepareCall(sql)) {

            // Call SQL Stored Procedure based on given params (date)
            cstmt.setDate(1, java.sql.Date.valueOf(ld));

            // Get tuple values and pass into internship program object
            try (ResultSet rs = cstmt.executeQuery()) {
                while (rs.next()) {
                    int fID = rs.getInt("f.field_id");
                    String fName = rs.getString("f.field_name");
                    int bID = rs.getInt("b.branch_id");
                    String bName = rs.getString("b.branch_name");
                    String location = rs.getString("b.location");
                    int COUNT = rs.getInt("program_count");

                    fields_branches.add(new SecondStoredProcedure(fID, fName, bID, bName, location, COUNT));
                }
            }
        } catch (SQLException ex){
            System.out.println("ERROR in calling STORED PROCEDURE 'internship_program_period_rep'.");
            System.out.println(ex.getMessage());
        }
        return fields_branches;
    }
}