package week05;

import week05.studentsystem.StudentApp;
import week05.employeesystem.EmployeeApp;
import week05.vehiclerental.VehicleApp;
import java.util.Scanner;

public class Week05Menu {
    public static void showMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n---- WEEK 5 SUBMENU ----");
            System.out.println("1. Student System");
            System.out.println("2. Employee System");
            System.out.println("3. Vehicle Rental");
            System.out.println("0. Back to Main Menu (<--)");
            System.out.print("Select a project: ");
            
            int projectChoice = scanner.nextInt();
            
            System.out.println();
            
            switch (projectChoice) {
                case 1:
                    new StudentApp().startApp();
                    break;
                case 2:
                    new EmployeeApp().startApp();
                    break;
                case 3: 
                    new VehicleApp().startApp();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option! Try again.");
            }
        }
    }
}
