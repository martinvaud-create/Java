package equipment.defensive;

/**
 * The type Shield.
 */
public class Shield extends DefensiveEquipment{


    /**
     * Instantiates a new Shield.
     *
     * @param name     the name
     * @param deflevel the deflevel
     */
    public Shield(String name, int deflevel) {
        super(name, "Shield", deflevel);
    }


    @Override
    public String toString() {
        return "Potion: " + super.toString();
    }

}

