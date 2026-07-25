package week05.studentsystem;

public class Student extends Person {
    private String studentId;
    private double gpa;
    public Student(String name, int age,
            
    String studentId, double gpa) {
        super(name, age);
        this.studentId = studentId;
        this.gpa = gpa;
    }
    public void study() {
        System.out.println(name + " is studying.");
    }
    
    public boolean isHonor(){
        if(gpa >= 3.50){
            return true;
        }else{
            return false;
        }
    }
    
    public void printStudentInfo() {
        System.out.println("===== Student Information =====");
        printInfo();
        System.out.println("Student ID : " + studentId);
        System.out.println("GPA : " + gpa);
    }
}
