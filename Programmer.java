package Abstract;

import java.util.Scanner;

public class Programmer extends Employee{
    Scanner sc=new Scanner(System.in);
    @Override
    public double calculateSalary(double amount) {
        int salary=40000;
        salary+=amount;
        return salary;
    }

    @Override
    public void displayInfo() {
        String name=sc.nextLine();
        int id=sc.nextInt();
        System.out.println("Employee id: "+ id);
        System.out.println("Employee name: "+ name);
        System.out.println("Employee type: Programmer");
        System.out.println("Employer salary: "+calculateSalary(15000));
    }
}
