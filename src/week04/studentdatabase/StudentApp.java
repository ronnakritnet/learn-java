package week04.studentdatabase;

import java.util.Scanner;

public class StudentApp {
    public void startApp(){
        Student[] students = {
            new Student("65010001", "Sonchai", 20, 3.20),
            new Student("65010002", "Suda", 21, 3.85),
            new Student("65010003", "Anan", 19, 2.95),
            new Student("65010004", "Malee", 20, 3.60),
            new Student("65010005", "Narin", 22, 3.40),
        };
        
        System.out.println("Student Database");
        
        double sumGPA = 0.0;
        double highestGPA = 0.0;
        for (int i = 0; i < students.length; i++) {
            Student student = students[i];
            student.printInfo();
            
            double currentGPA = students[i].getGpa();
            sumGPA = sumGPA + currentGPA;
            
            if(currentGPA > highestGPA){
                highestGPA = currentGPA;
            }
        }
        double averageGPA = sumGPA / students.length;
        System.out.println("Average GPA: " + averageGPA);
        System.out.println("Highest  GPA: " + highestGPA);
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Student ID to search: ");
        String targetId = scanner.nextLine();
        
        boolean isFound = false;
        for (int i = 0; i < students.length; i++) {
            String currentId = students[i].getStudentId();
            if(targetId .equals(currentId)){
                Student student = students[i];
                System.out.println("Student found");
                student.printInfo();
                isFound = true;
                break;
            }
        }
        if (!isFound) {
            System.out.println("Student not found");
        }
    }
}
