package Abstract;

abstract public class Person {
    abstract public void eat();
    abstract public void exercise();

    public static void main(String[] args) {
        Athelete a=new Athelete();
        LazyPerson lp= new LazyPerson();
        a.eat();
        a.exercise();
        lp.eat();
        lp.exercise();
    }
}
