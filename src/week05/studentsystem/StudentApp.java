package week05.studentsystem;

public class StudentApp {
    public void startApp(){
        Student[] student = {
            new Student("Alice", 20, "67010001", 3.75),
            new Student("John", 20, "67010002", 2.50),
            new Student("Pork", 20, "67010003", 4.00),
        };
        
        student[2].birthday();

        for (Student s : student) {
            s.printStudentInfo();
            s.walk();
            s.study();
            System.out.println("Is Honor: " + s.isHonor());
            System.out.println("-------------------------");
        }
    }
}
