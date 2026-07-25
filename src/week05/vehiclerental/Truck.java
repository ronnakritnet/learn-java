package week05.vehiclerental;

public class Truck extends Vehicle {
    private double loadCapacity;
    
    public Truck(String licensePlate, String brand, double baseRatePerDay, double loadCapacity) {
        super(licensePlate, brand, baseRatePerDay);
        this.loadCapacity = loadCapacity;
    }
    @Override
    public void displayType() {
        System.out.println("Type : Truck");
    }
    
    @Override
    public double calculateRentalCost(int days) {
        double serviceFee = 1000 * days;
        return super.calculateRentalCost(days) + serviceFee;
    }
}