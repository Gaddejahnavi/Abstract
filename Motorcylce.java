package Abstract;
import java.util.*;
public class Motorcylce extends Vehicle {
    Scanner sc=new Scanner(System.in);
    @Override
    public void startEngine() {
        System.out.println("Enter the signal: ");
        int signal = sc.nextInt();
        if (signal == 1) {
            System.out.println("Start the engine");
        }
    }
    public void stopEngine() {
        System.out.println("Enter the signal: ");
        int signal = sc.nextInt();
        if (signal == 0) {
            System.out.println("Stop the engine");
        }
    }
}
