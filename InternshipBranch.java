public class InternshipBranch {
    private int branchID;
    private String branchName;
    private String location;

    public InternshipBranch(int b_id, String b_name, String location){
        this.branchID = b_id;
        this.branchName = b_name;
        this.location = location;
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
}
