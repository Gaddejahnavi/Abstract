package Abstract;

public class Circle extends Shape{
    public void calculateArea() {
        double radius=5;
        double area;
        area=3.14*radius*radius;
        System.out.println("Area of a Circle"+area);
    }
    public void calculatePerimeter() {
        double radius=5;
        double perimeter;
        perimeter=2*3.14*radius;
        System.out.println("Perimeter of a Circle"+perimeter);
    }
}
