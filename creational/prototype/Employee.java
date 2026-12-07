package creational.prototype;

public class Employee implements Clonable{

    private long id;
    private String name;
    private String department;
    private String instituteName;
    private String pincode;
   
    public Employee(Employee proto){
        this.department=proto.department;
        this.instituteName=proto.instituteName;
        this.pincode=proto.pincode;
    }

     public Employee(long id,String name,String department,String instituteName,String pincode){
        this.id=id;
        this.name=name;
        this.department=department;
        this.instituteName=instituteName;
        this.pincode=pincode;
    }


    @Override
    public Clonable clone(){
        return new Employee(this);
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getInstituteName() {
        return instituteName;
    }

    public void setInstituteName(String instituteName) {
        this.instituteName = instituteName;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    @Override 
    public String toString(){
        return new String("id : [ "+this.id+" ] "+" name : ["+this.name+" ] "+" department : [ "+this.department+" ] "+" institute name : ["+this.instituteName+" ] ");
    }
}
