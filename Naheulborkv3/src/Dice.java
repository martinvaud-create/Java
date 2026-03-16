import java.util.Random;

/**
 * The type Dice.
 */
public class Dice {

    /**
     * The Rand.
     */
    Random rand = new Random();


    /**
     * Roll int.
     *
     * @param maxValue the max value
     * @return the int
     */
    public int roll(int maxValue) {
        return rand.nextInt(maxValue) + 1;
    }



}
