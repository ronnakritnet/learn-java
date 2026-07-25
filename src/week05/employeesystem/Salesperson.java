package week05.employeesystem;

public class Salesperson extends Employee {
    private double salesAmount;
    public Salesperson(String employeeId, String name, double salary, double salesAmount) {
        super(employeeId, name, salary);
        this.salesAmount = salesAmount;
    }

    @Override
    public double calculateBonus() {
        return salesAmount * 0.10;
    }
    
    @Override
    public void work(){
        System.out.println(name + " is Sales Person.");
    }
}
