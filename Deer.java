package Abstract;

public class Deer extends Animal1{
    @Override
    public void eat() {
        System.out.println("Deer eats grass");
    }

    @Override
    public void sleep() {
        System.out.println("Deer sleeps in cattle");
    }
}
