public class SecondStoredProcedure {
    private int fieldID;
    private String fieldName;
    private int branchID;
    private String branchName;
    private String location;
    private int countPrograms;
    
    public SecondStoredProcedure(int f_id, String f_name, int b_id, String b_name, String location, int COUNT){
        this.fieldID = f_id;
        this.fieldName = f_name;
        this.branchID = b_id;
        this.branchName = b_name;
        this.location = location;
        this.countPrograms = COUNT;
    }

    public int getFieldID(){
        return this.fieldID;
    }

    public String getFieldName(){
        return this.fieldName;
    }

    public int getBranchID(){
        return this.branchID;
    }

    public String getBranchName(){
        return this.branchName;
    }

    public String getLocation(){
        return this.location;
    }

    public int getCountPrograms(){
        return this.countPrograms;
    }
}