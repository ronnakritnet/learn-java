package week03.studentmanagement;

public class Student {
    private String studentId;
    private String name;
    private int age;
    private double gpa;

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
    
    public Student(){
    
    }
    
    public Student(String studentId, String name, int age, double gpa){
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }
    
    public void printInfo(){
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
    }
}
