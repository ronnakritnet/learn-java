package week05.employeesystem;

public class EmployeeApp {
    public void startApp(){
        Employee employee = new Employee("E001", "Anan", 25000);
        Employee manager = new Manager("M001", "Mali", 50000, "IT");
        Employee programmer = new Programmer("P001", "Somchai", 35000, "Java");
        Employee salesperson = new Salesperson("S001", "John", 30000, 20000);
        
        Employee[] employees = {employee, manager, programmer, salesperson};
        
        Employee topBonusEmployee = employees[0];
        
        for (Employee e : employees) {
            System.out.println("--------------------");
            e.printInfo();
            e.work();
            System.out.println("Bonus : " + e.calculateBonus());
            
            if (e.calculateBonus() > topBonusEmployee.calculateBonus()) {
                topBonusEmployee = e;
            }
        }

        System.out.println("\n====================");
        System.out.println("Highest Bonus Employee: " + topBonusEmployee.name);
        System.out.println("Bonus Amount: " + topBonusEmployee.calculateBonus());
        System.out.println("====================");
    }
}
