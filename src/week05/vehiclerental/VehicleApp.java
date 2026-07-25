package week05.vehiclerental;

import java.util.Scanner;

public class VehicleApp {
    public void startApp(){
        Vehicle[] vehicles = {
        new Car("45-1234", "Toyota", 1200, 5),
        new Motorcycle("12-5678", "Honda", 500, 150),
        new Truck("70-9999", "Isuzu", 2500, 5.0),
        new Van("67-6543", "Toyota", 1500)
        };
        
        Scanner scanner = new Scanner(System.in);
        int rentalDays = 0;
        
        while(rentalDays <= 0){
            if(rentalDays <= 0){
                System.out.print("Enter rental days: ");
                rentalDays = scanner.nextInt();
            }
            System.out.println("Invalid input! Days must be greater than 0.");
        }
        Vehicle mostExpensive = vehicles[0];
        Vehicle cheapest = vehicles[0];
        
        for (Vehicle vehicle : vehicles) {
            System.out.println("======================");
            vehicle.displayType();
            vehicle.printInfo();
            System.out.println("Rental Days : " + rentalDays);
            double totalCost = vehicle.calculateRentalCost(rentalDays);
            System.out.println("Total Cost : " + totalCost );
            
            if (totalCost > mostExpensive.calculateRentalCost(rentalDays)){
                mostExpensive = vehicle;
            }
            if (totalCost < cheapest.calculateRentalCost(rentalDays)){
                cheapest = vehicle;
            }
        }
        
        System.out.println("\n====================");
        System.out.println("Most Expensive Vehicle: " + mostExpensive.calculateRentalCost(rentalDays));
        System.out.println("Cheapest Vehicle: " + cheapest.calculateRentalCost(rentalDays));
        System.out.println("====================");
    }
}
