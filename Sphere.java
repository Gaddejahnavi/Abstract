package Abstract;
import java.util.*;
public class Sphere extends Shape3D {
    Scanner sc=new Scanner(System.in);
    public void calculateVolume(){
        System.out.print("Enter the radius of a sphere: ");
        double radius=sc.nextInt();
        double volume=(4/3)*3.14*radius*radius*radius;
        System.out.println("Volume of sphere: "+volume);
    }

    @Override
    public void calculateSurfaceArea() {
        System.out.print("Enter the radius of a sphere: ");
        double radius=sc.nextInt();
        double surfaceArea=4*3.14*radius*radius;
        System.out.println("Surface area of a sphere: "+surfaceArea);
    }
}
