package week05.employeesystem;

public class Employee {
    protected String employeeId;
    protected String name;
    protected double salary;
    
    public Employee(String employeeId,String name, double salary) {
        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
    }
    
    public void work() {
        System.out.println(name + " performs general work.");
    }
    
    public double calculateBonus() {
        return salary * 0.05;
    }
    
    public void printInfo() {
        System.out.println("ID : " + employeeId);
        System.out.println("Name : " + name);
        System.out.println("Salary : " + salary);
    }
    
}
