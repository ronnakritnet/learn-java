package week05.employeesystem;

public class Programmer extends Employee {
    private String programmingLanguage;
    
    public Programmer(String employeeId, String name, double salary, String programmingLanguage) {
        super(employeeId, name, salary);
        this.programmingLanguage = programmingLanguage;
    }
    
    @Override
    public void work() {
        System.out.println(name + " develops software using " + programmingLanguage + ".");
    }
    @Override
    public double calculateBonus() {
        return salary * 0.10;
    }
    
    public void debugProgram() {
        System.out.println(name + " is debugging a program.");
    }
}
