package week03;

import java.util.Scanner;
import week03.studentmanagement.StudentApp;
import week03.bookmanagement.BookApp;
import week03.employeemanagement.EmployeeApp;

public class Week03Menu {
        public static void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n---- WEEK 3 SUBMENU ----");
            System.out.println("1. Student management");
            System.out.println("2. Book management");
            System.out.println("3. Employee management");
            System.out.println("0. Back to Main Menu (<--)");
            System.out.print("Select a project: ");
            
            int projectChoice = scanner.nextInt();
            
            System.out.println();
            
            switch (projectChoice) {
                case 1:
                    new StudentApp().startApp();
                    break;
                case 2:
                    new BookApp().startApp();
                    break;
                case 3:
                    new EmployeeApp().startApp();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
