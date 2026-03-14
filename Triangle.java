package Abstract;

public class Triangle extends Shape{
        public void calculateArea() {
            double base=6; double height=5;
            double area;
            area=0.5*base*height;
            System.out.println("Area of a Triangle" + area);
        }
        public void calculatePerimeter() {
            double a=2;
            double b=3;
            double c=4;
            double perimeter;
            perimeter=a+b+c;
            System.out.println("Perimeter of a Triangle"+perimeter);
        }
}
