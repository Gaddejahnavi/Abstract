package Abstract;

public class Violin extends Instrument{
    @Override
    public void play() {
        System.out.println("A violin is played with a bow or sometimes plucked with fingers.");
    }

    @Override
    public void tune() {
        System.out.println("A violin has a sweet, expressive, and emotional tone.");
    }
}
