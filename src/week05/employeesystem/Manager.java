package week05.employeesystem;

public class Manager extends Employee {
    private String department;
    
    public Manager(String employeeId, String name, double salary, String department) {
        super(employeeId, name, salary);
        this.department = department;
    }
    
    @Override
    public void work() {
        System.out.println(name + " manages the " + department + " department.");
    }
    
    @Override
    public double calculateBonus() {
        return salary * 0.20;
    }
    
    public void conductMeeting() {
        System.out.println(name + " conducts a meeting.");
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Department: " + department);
    }
    
    
}