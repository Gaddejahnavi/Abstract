package Abstract;

abstract public class Animal1 {
    public abstract void eat();
    public abstract void sleep();

    public static void main(String[] args) {
        Lion1 l1=new Lion1();
        Tiger1 t1=new Tiger1();
        Deer d1=new Deer();
        l1.eat();
        l1.sleep();
        t1.eat();
        t1.sleep();
        d1.eat();
        d1.sleep();
    }
}
