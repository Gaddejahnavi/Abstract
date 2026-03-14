package Abstract;

import java.util.Scanner;

public class CurrentAccount extends BankAccount {
    Scanner sc= new Scanner(System.in);
    @Override


    public void deposit(double amount) {
        System.out.println("Previous amount: " + amount);
        System.out.println("Enter the deposited amount: ");
        double deposit=sc.nextInt();
        amount=amount+deposit;
        System.out.println("Deposited amount: "+deposit);
        System.out.println("Present balance: "+ amount);
    }

    @Override
    public void withdraw(double amount) {
        System.out.println("Previous amount: "+ amount);
        System.out.println("Enter the withdrawl amount: ");
        double withdraw =sc.nextInt();
        if(amount>withdraw && amount>1000){
            System.out.println("Withdrawl amount: "+withdraw);
            System.out.println("Present balance: "+ amount);
        }else{
            System.out.println("Isufficient balance!");
        }
    }
}
