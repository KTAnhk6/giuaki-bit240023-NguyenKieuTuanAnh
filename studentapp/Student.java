package studentapp;
public class Student{
    private String id;
    private String name;
    private Double gpa;
    public Student(String id, String name, Double gpa){
        this.id=id;
        this.name=name;
        this.gpa=gpa;
    }
    public String getId() { return id;}
    public void setId(String id) { this.id = id;}
    public String getname(){return name;}
    public void setName(String name){ this.name=name;}
    public Double getgpa() { return gpa; }
    public void setGpa(Double gpa) { this.gpa = gpa;}
    @Override
    public String toString() {
        return "Student[ID=" + id + ", Name=" + name + ", GPA=" + gpa + "]";
    }
}