package week05.vehiclerental;

public class Car extends Vehicle {
    private int seatCount;
    public Car(String licensePlate, String brand, double baseRatePerDay, int seatCount) {
        super(licensePlate, brand, baseRatePerDay);
        this.seatCount = seatCount;
    }
    
    @Override
    public void displayType() {
        System.out.println("Type : Car");
    }
    
    @Override
    public double calculateRentalCost(int days) {
        double insuranceFee = 500;
        return super.calculateRentalCost(days)
        + insuranceFee;
    }
}