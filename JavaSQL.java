// FOR MERGING DATA EXPORT .SQL SCRIPTS
// copy *.sql merged.sql

import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import java.time.LocalDate;

/**
 * Unpaid Internship JavaSQL Program.
 * @author Benjamin Herbert Co
 * @author Kristine Claire Gan
 * @author Marco Macasaet
 * @author Yvan Sacramento
 */
public class JavaSQL{

    // Connection string
    private static final String URL = "jdbc:mysql://localhost:3306/unpaid_internship";
    private static final String USER = "root";
    private static final String PASSWORD = "Z4nk4Th3Gr33n3stG04t!!"; // Add password for MySQL/Postgres

    private static Connection conn = null;

    /**
     * Main method (currently for testing purposes).
     * @param args CMD Line Arguments
     */
    public static void main(String[] args) {
        System.out.println("Starting DB Connection...");
        connectDB();
        String itemsF[] = {"field_id", "field_name"};
        String itemsIP[] = {"internship_program_id", "program_name", "field_id",
        "branch_id",  "internship_start_date", "internship_end_date",
        "application_start_date", "application_end_date", 
        "required_year_level", "program_status"};
        String itemsIB[] = {"branch_id", "branch_name", "location"};

        List<FieldOfWork> f = getFieldOfWorkRecord(itemsF, 0, "");
        for(FieldOfWork fs : f){
            System.out.println(fs.getFieldID() + ", " + fs.getFieldName());
        }
        System.out.println("----------------");

        List<InternshipProgram> ip = getInternshipProgramRecord(itemsIP, 0, "", 0, 0, null, null, null, null, 0, "ACTIVE");
        for(InternshipProgram p : ip){
            System.out.println(p.getProgramID() + ", " + p.getProgramName());
        }

        // LocalDate now = LocalDate.now();
        // addInternshipProgramRecord("Test", 0, 0, now, now, now, now, 1);
        updInternshipProgramRecord(
            12, "", 0, 0, null, null, null, null, 0, "ACTIVE", 
            14, "", 0, 0, null, null, null, null, 0, "ACTIVE");
        System.out.println("----------------");

        List<InternshipBranch> ib = getInternshipBranchRecord(itemsIB, 0,"",""); //Selects ALL from internship branch records
        for(InternshipBranch b : ib){
            System.out.println(b.getBranchID() + ", " + b.getBranchName());
        }
        System.out.println("----------------");

        LocalDate date = LocalDate.of(2027, 2, 10);
        // IMPORTANT NOTE: When passing <int> param, make sure to
        //                 input whole number without the '00'!
        List<InternshipProgram> airr = getAvailInternRecoRep(date, 10);

        for(InternshipProgram i : airr){
            System.out.println(i.getProgramID() + ", " + i.getProgramName());
        }
        System.out.println("----------------");

        List <SecondStoredProcedure> ippr = getInternProgPeriodRep(date);
        for(SecondStoredProcedure i : ippr){
            System.out.println(i.getFieldName() + ", " + i.getBranchName() + " ---> " + i.getCountPrograms());
        }
        System.out.println("----------------");

        // Close DB connection
        try{
            conn.close();
        } catch (SQLException ex){
            System.out.println("ERROR encountered in closing DB connection.");
            System.out.println(ex.getMessage());
        }
    } 

    /** */
    public static List<FieldOfWork> getFieldOfWorkRecord(String items[], int field_id, String field_name){
        StringBuilder query = new StringBuilder();  // Var for holding string of SQL query statement
        List<Object> params = new ArrayList<>();    // List that contains available, non-blank conditions for WHERE statements
        List<FieldOfWork> branches = new ArrayList<>();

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
            query.append(" AND field_name = ?");
            params.add(field_name.trim());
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
                branches.add(new FieldOfWork(ID, NAME));
            }

            rs.close();
            stmt.close();

        } catch(SQLException ex){
            System.out.println("ERROR! encountered in getting field of work record.");
            System.out.println(ex.getMessage());
        }
        return branches;
    }

    /** */
    public static void delFieldOfWorkRecord(int field_id, String field_name){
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

    /** */
    public static void addFieldOfWorkRecord(int field_id, String field_name){
        StringBuilder query = new StringBuilder();
        query.append(" INSERT INTO field_of_work_records (branch_name, location) VALUES (?, ?)");
        
        // Check if "NOT NULL" parameters are empty or null; end method call if so
        if(field_id!=0 || field_name.isEmpty() || field_name==null){
            System.out.println("ERROR! Insufficient parameters were passed. Exiting add operation.");
            return;
        }
        
        try{
            PreparedStatement stmt = conn.prepareCall(query.toString());
            stmt.setInt(1, field_id);
            stmt.setString(2, field_name);

            int rowsAffected = stmt.executeUpdate();
            System.out.println("INSERT operation successfully executed for " + rowsAffected + " row(s).");

            stmt.close();

        }catch(SQLException ex){
            System.out.println("ERROR encountered in adding field of work record.");
            System.out.println(ex.getMessage());
        }
    }

    /** */
    public static void updFieldOfWorkRecord(int old_field_id, String old_field_name, int new_field_id, String new_field_name){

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
     * Gets record of internship branches based on parameters.
     * @return List of selected internship program objects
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
        List<InternshipProgram> branches = new ArrayList<>();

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
                branches.add(new InternshipProgram(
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
        return branches;
    }

    /** */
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
    }

    /** */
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
    }

    /** */
    public static void updInternshipProgramRecord(
    int         old_internship_program_id,  String      old_program_name,
    int         old_field_id,               int         old_branch_id,
    LocalDate   old_internship_start_date,  LocalDate   old_internship_end_date,
    LocalDate   old_application_start_date, LocalDate   old_application_end_date,
    int         old_required_year_level,    String      old_program_status,
    int         new_internship_program_id,  String      new_program_name,
    int         new_field_id,               int         new_branch_id,
    LocalDate   new_internship_start_date,  LocalDate   new_internship_end_date,
    LocalDate   new_application_start_date, LocalDate   new_application_end_date,
    int         new_required_year_level,    String      new_program_status
    ){
        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" UPDATE internship_program_records SET branch_id = branch_id ");

        if(new_program_status != null && !new_program_status.isBlank()){
            String status = new_program_status.trim();
            if(!status.equals("ACTIVE") && !status.equals("INACTIVE")){
                System.out.println("ERROR! Wrong input value for program status (either 'ACTIVE' or 'INACTIVE' ONLY).");
                return;
            }
        }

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
        if(new_program_status != null && !new_program_status.isBlank()){
            query.append(", program_status = ? ");
            params.add(new_program_status.trim());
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
        if(old_program_status != null && !old_program_status.isBlank()){
            query.append(" AND program_status = ? ");
            params.add(old_program_status.trim());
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
    }

    /**
     * Gets record of internship branches based on parameters.
     * @param items Items to be selected from record
     * @param branch_id Unique ID of internship branch
     * @param branch_name Name of internship branch
     * @param location Name of location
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
     * Deletes a given internship branch record.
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
     * @param where_branch_id ID number to be used in selecting the tuple to update
     * @param where_branch_name Branch name to be used in selecting the tuple to update
     * @param where_location Location name to be used in selecting the tuple to update
     * @param set_branch_id ID number to be set to the selected tuple
     * @param set_branch_name Branch name to be set to the selected tuple
     * @param set_location Location name to be set to the selected tuple
     */
    public static void updInternshipBranchRecord(int where_branch_id, String where_branch_name, String where_location, int set_branch_id, String set_branch_name, String set_location){

        StringBuilder query = new StringBuilder();
        List<Object> params = new ArrayList<>();
        query.append(" UPDATE internship_branch_records SET branch_id = branch_id ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(set_branch_id!=0){
            query.append(", branch_id = ? ");
            params.add(set_branch_id);
        }
        if(set_branch_name!=null && !set_branch_name.isBlank()){
            query.append(", branch_name = ?");
            params.add(set_branch_name.trim());
        }
        if(set_location!=null && !set_location.isBlank()){
            query.append(", location = ? ");
            params.add(set_location.trim());
        }
        query.append(" WHERE 0=0 ");

        // Append conditions to query that have actual values inputted (ie. not null and not empty)
        if(where_branch_id!=0){
            query.append(" AND branch_id = ? ");
            params.add(where_branch_id);
        }
        if(where_branch_name!=null && !where_branch_name.isBlank()){
            query.append(" AND branch_name = ?");
            params.add(where_branch_name.trim());
        }
        if(where_location!=null && !where_location.isBlank()){
            query.append(" AND location = ? ");
            params.add(where_location.trim());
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
     * Runs the stored procedure for getting the available internship recommendations report.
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
            System.out.println("ERROR in calling STORED PROCEDURE. Please try again.");
        }
        return internships;
    }

    /**
     * Runs the stored procedure for getting the internship program period report.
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
            System.out.println("ERROR in calling STORED PROCEDURE 'getInternProgPeriodRep'. Please try again.");
            System.out.println(ex.getMessage());
        }
        return fields_branches;
    }
}