package Abstract;
import java.util.*;
public class Cube extends Shape3D{
    Scanner sc=new Scanner(System.in);

    @Override
    public void calculateVolume() {
        System.out.print("Enter the side of a cube: ");
        double side=sc.nextInt();
        System.out.println("Volume of a cube: "+ side*side*side);
    }

    @Override
    public void calculateSurfaceArea() {
        System.out.print("Enter the side of a cube: ");
        double side=sc.nextInt();
        System.out.println("Surface area of a cube: "+ 6*side*side);
    }
}
