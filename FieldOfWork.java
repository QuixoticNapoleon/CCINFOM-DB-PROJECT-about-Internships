public class FieldOfWork {
    private int fieldID;
    private String fieldName;

    public FieldOfWork(int f_id, String f_name){
        this.fieldID = f_id;
        this.fieldName = f_name;
    }

    public int getFieldID(){
        return this.fieldID;
    }

    public String getFieldName(){
        return this.fieldName;
    }
}
