public class AcademicDegreeProgram{
    private int degreeProgramID;
    private String degreeProgramName;
    private int fieldID;

    public AcademicDegreeProgram(int d_id, String d_name, int f_id){
        this.degreeProgramID = d_id;
        this.degreeProgramName = d_name;
        this.fieldID = f_id;
    }

    public int getDegreeProgramID(){
        return this.degreeProgramID;
    }

    public String getDegreeProgramName(){
        return this.degreeProgramName;
    }

    public int getFieldID(){
        return this.fieldID;
    }
}