package Abstract;

public class Rectangle extends Shape2D{
    @Override
    public void resize() {
        System.out.println("resize the rectangle into 2 times larger");
    }

    @Override
    public void draw() {
        System.out.println("draw the rectangle");
    }
}
