package week05.studentsystem;


public class Person {
    protected String name;
    protected int age;
    
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    public void walk() {
        System.out.println(name + " is walking.");
    }
    
    public void birthday(){
        this.age++;
    }
    
    public void printInfo() {
        System.out.println("Name : " + name);
        System.out.println("Age : " + age);
    }
}