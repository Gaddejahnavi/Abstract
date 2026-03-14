package Abstract;

public class Tiger1 extends Animal1{
    @Override
    public void eat() {
        System.out.println("Tiger eats meat");
    }

    @Override
    public void sleep() {
        System.out.println("Tiger sleeps in den");
    }
}
