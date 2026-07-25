package learnjava;

import java.util.Scanner;
import week03.Week03Menu;
import week04.Week04Menu;
import week05.Week05Menu;
//import week06.Week06Menu;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n==================================");
            System.out.println("         MAIN MENU (WEEKS)        ");
            System.out.println("==================================");
            System.out.println("3. Week 3");
            System.out.println("4. Week 4");
            System.out.println("5. Week 5");
            System.out.println("0. Exit Program");
            System.out.print("Select a Week: ");
            
            int weekChoice = scanner.nextInt();
            
            switch (weekChoice) {
                case 3:
                    Week03Menu.showMenu(scanner);
                    break;
                case 4:
                    Week04Menu.showMenu(scanner); 
                    break;
                    
                case 5:
                    Week05Menu.showMenu(scanner);
                    break;
                /*
                case 6:
                    Week05Menu.showMenu(scanner);
                break;
                */
                case 0:
                    System.out.println("Thank you! Exiting program...");
                    scanner.close();
                    System.exit(0);
                    
                default:
                    System.out.println("Invalid week selection! Try again.");
            }
        }
    }
}