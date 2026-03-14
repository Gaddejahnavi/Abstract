package Abstract;

abstract public class Shape2D {
    abstract public void draw();
    abstract public void resize();

    public static void main(String[] args) {
        Circle1 c1=new Circle1();
        Rectangle r= new Rectangle();
        c1.draw();
        c1.resize();
        r.draw();
        r.resize();
    }
}
