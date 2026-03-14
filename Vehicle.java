package Abstract;

abstract public class Vehicle {
    abstract public void startEngine();
    abstract public void stopEngine();

    public static void main(String[] args) {
        Car c=new Car();
        Motorcylce m=new Motorcylce();
        c.startEngine();
        c.stopEngine();
        m.startEngine();
        m.stopEngine();
    }
}
