package week05.vehiclerental;

public class Vehicle {
    protected String licensePlate;
    protected String brand;
    protected double baseRatePerDay;
    
    public Vehicle(String licensePlate, String brand, double baseRatePerDay) {
        this.licensePlate = licensePlate;
        this.brand = brand;
        this.baseRatePerDay = baseRatePerDay;
    }
    
    public void displayType() {
        System.out.println("Vehicle");
    }
    
    public double calculateRentalCost(int days) {
        if(days >= 7){
            return (baseRatePerDay * days) * 0.90;
        }else {
        return baseRatePerDay * days;
        }
    }
    
    public void printInfo() {
        System.out.println("License Plate : " + licensePlate);
        System.out.println("Brand : " + brand);
        System.out.println("Rate/Day : " + baseRatePerDay);
    }
}