package week05.vehiclerental;

public class Motorcycle extends Vehicle {
    private int engineSize;
    
    public Motorcycle(String licensePlate, String brand, double baseRatePerDay, int engineSize) {
        super(licensePlate, brand, baseRatePerDay);
        this.engineSize = engineSize;
    }
    
    @Override
    public void displayType() {
        System.out.println("Type : Motorcycle");
    }
    
    @Override
    public double calculateRentalCost(int days) {
        return super.calculateRentalCost(days);
    }
}