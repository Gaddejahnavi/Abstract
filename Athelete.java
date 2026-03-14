package Abstract;

public class Athelete extends Person{
    @Override
    public void eat() {
        System.out.println("An athelete eats energy giving food");
    }

    @Override
    public void exercise() {
        System.out.println("An athelete do exercise daily");
    }
}
