public class Student {
    private int studentID;
    private String studentName;
    private int degreeProgramID;
    private int age;
    private String location;
    private String university;
    private int yearLevel;

    public Student(int s_id, String s_name, int d_id, int age,
    String location, String university, int yL){
        this.studentID = s_id;
        this.studentName = s_name;
        this.degreeProgramID = d_id;
        this.age = age;
        this.location = location;
        this.university = university;
        this.yearLevel = yL;
    }

    public int getStudentID(){
        return this.studentID;
    }

    public String getStudentName(){
        return this.studentName;
    }

    public int getDegreeProgramID(){
        return this.degreeProgramID;
    }

    public int getAge(){
        return this.age;
    }

    public String getLocation(){
        return this.location;
    }

    public String getUniversity(){
        return this.university;
    }

    public int getYearLevel(){
        return this.yearLevel;
    }
}
