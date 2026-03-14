package Abstract;

public abstract class Shape {
    abstract public void calculateArea();
    abstract public void calculatePerimeter();

    public static void main(String[] args) {
        Triangle t1=new Triangle();
        Circle c1=new Circle();
        t1.calculateArea();
        t1.calculatePerimeter();
        c1.calculateArea();
        c1.calculatePerimeter();
    }
}
