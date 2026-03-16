package equipment.defensive;

/**
 * The type Potion.
 */
public class Potion extends DefensiveEquipment{

    /**
     * Instantiates a new Potion.
     *
     * @param name     the name
     * @param deflevel the deflevel
     */
    public Potion(String name, int deflevel) {
        super(name, "Potion", deflevel);
    }


    @Override
    public String toString() {
        return "Potion: " + super.toString();
    }

}
