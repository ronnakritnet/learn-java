package week04;

import java.util.Scanner;
import week04.studentdatabase.StudentApp;
import week04.courseregistration.CourseApp;

public class Week04Menu {
    public static void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n---- WEEK 4 SUBMENU ----");
            System.out.println("1. Student GPA Application");
            System.out.println("2. Course Registration Application");
            System.out.println("0. Back to Main Menu (<--)");
            System.out.print("Select a project: ");
            
            int projectChoice = scanner.nextInt();
            
            System.out.println();
            
            switch (projectChoice) {
                case 1:
                    new StudentApp().startApp();
                    break;
                case 2:
                    new CourseApp().startApp();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}