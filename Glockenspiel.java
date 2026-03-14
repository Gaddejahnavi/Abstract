package Abstract;

public class Glockenspiel extends Instrument{
    @Override
    public void play() {
        System.out.println("A Glockenspiel is played by striking the bars with mallets.");
    }

    @Override
    public void tune() {
        System.out.println("A Glockenspiel produces a bright, clear, and bell-like sound.");
    }
}
