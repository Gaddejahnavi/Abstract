package Abstract;

abstract public class Shape3D {
    abstract public void calculateVolume();
    abstract public void calculateSurfaceArea();

    public static void main(String[] args) {
        Sphere sp=new Sphere();
        Cube cu=new Cube();
        sp.calculateVolume();
        sp.calculateSurfaceArea();
        cu.calculateVolume();
        cu.calculateSurfaceArea();
    }
}
