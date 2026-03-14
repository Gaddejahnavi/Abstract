package Abstract;

abstract public class Instrument {
    abstract public void play();
    abstract public void tune();

    public static void main(String[] args) {
        Glockenspiel gs=new Glockenspiel();
        Violin v=new Violin();
        gs.play();
        v.play();
        gs.tune();
        v.tune();
    }
}
