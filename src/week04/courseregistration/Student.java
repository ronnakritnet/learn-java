package week04.courseregistration;

public class Student {
    private String studentId;
    private String name;

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String StudentId) {
        this.studentId = StudentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public Student(String studentId, String name){
        this.studentId = studentId;
        this.name = name;
    }
    
    public Student() {
        
    }
    
    public void printInfo(){
        System.out.println(studentId + " " + name);
    }
}
