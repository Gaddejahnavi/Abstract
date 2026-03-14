package Abstract;

public class LazyPerson extends Person{
    @Override
    public void eat() {
        System.out.println("A LazyPerson always eats junk food");
    }

    @Override
    public void exercise() {
        System.out.println("A LazyPerson wont do exercises");
    }
}
