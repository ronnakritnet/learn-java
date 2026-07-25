package week05.vehiclerental;

public class Van extends Vehicle {

    public Van(String licensePlate, String brand, double baseRatePerDay) {
        super(licensePlate, brand, baseRatePerDay);
    }

    @Override
    public void displayType() {
        System.out.println("Type : Van");
    }
    
    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Insurance cost: 800");
    }

    @Override
    public double calculateRentalCost(int days) {
        return super.calculateRentalCost(days) + 800;
    }
}
