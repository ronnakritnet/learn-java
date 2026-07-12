package week04.courseregistration;

public class CourseApp {
    public void startApp(){
        Student[] students = {
            new Student("65010001", "Sonchai"),
            new Student("65010002", "Suda"),
            new Student("65010003", "Anan"),
            new Student("65010004", "Malee"),
            new Student("65010005", "Narin"),
        };


        Course[] courses = {
            new Course("CE204", "OOP")
        };
        
        courses[0].printInfo();
        System.out.println("Registered Students");
        
        for (int i = 0; i < students.length; i++) {
            courses[0].register(students[i]);
        }
        courses[0].showStudent();
    }
}
