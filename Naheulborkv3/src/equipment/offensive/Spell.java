package equipment.offensive;

/**
 * The type Spell.
 */
public class Spell extends OffensiveEquipment{

    /**
     * Instantiates a new Spell.
     *
     * @param name     the name
     * @param atklevel the atklevel
     */
    public Spell(String name, int atklevel) {
    super(name, "Spell", atklevel);

}

    @Override
    public String toString() {
        return "Spell: " + super.toString();
    }



}
