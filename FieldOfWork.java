public class FieldOfWork {
    private int fieldID;
    private String fieldName;
    private String category;

    public FieldOfWork(int f_id, String f_name, String category){
        this.fieldID = f_id;
        this.fieldName = f_name;
        this.category = category;
    }

    public int getFieldID(){
        return this.fieldID;
    }

    public String getFieldName(){
        return this.fieldName;
    }

    public String getCategory(){
        return this.category;
    }
}
