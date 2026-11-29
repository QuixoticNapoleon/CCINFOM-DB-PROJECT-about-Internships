import java.time.LocalDate;

public class InternshipProgram {
    
    private int programID;
    private String programName;
    private int fieldID;
    private int branchID;
    private LocalDate inStartDate;
    private LocalDate inEndDate;
    private LocalDate apStartDate;
    private LocalDate apEndDate;
    private int reqYrLvl;
    private String status;

    public InternshipProgram(int p_id, String p_name, int f_id, int b_id, 
        LocalDate iSD, LocalDate iED, LocalDate aSD, LocalDate aED, int rYL, String status){
        this.programID = p_id;
        this.programName = p_name;
        this.fieldID = f_id;
        this.branchID = b_id;
        this.inStartDate = iSD;
        this.inEndDate = iED;
        this.apStartDate = aSD;
        this.apEndDate = aED;
        this.reqYrLvl = rYL;
        this.status = status;
    }

    public int getProgramID(){
        return this.programID;
    }

    public String getProgramName(){
        return this.programName;
    }

    public int getFieldID(){
        return this.fieldID;
    }

    public int getBranchID(){
        return this.branchID;
    }

    public LocalDate getInStartDate(){
        return this.inStartDate;
    }

    public LocalDate getInEndDate(){
        return this.inEndDate;
    }

    public LocalDate getApStartDate(){
        return this.apStartDate;
    }

    public LocalDate getApEndDate(){
        return this.apEndDate;
    }

    public int getReqYrLvl(){
        return this.reqYrLvl;
    }

    public String getStatus(){
        return this.status;
    }
}
