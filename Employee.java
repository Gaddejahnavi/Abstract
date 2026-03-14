package Abstract;

abstract public class Employee {
    abstract public double calculateSalary(double amount);
    abstract public void displayInfo();

    public static void main(String[] args) {
        Programmer p1=new Programmer();
        Manager m1= new Manager();
        p1.displayInfo();
        m1.displayInfo();

    }
}
