package Abstract;

public class Circle1 extends Shape2D{
    @Override
    public void draw() {
        System.out.println("draw the circle");
    }

    @Override
    public void resize() {
        System.out.println("resize the circle into 3 times smaller");
    }
}
