package equipment.offensive;

/**
 * The type Weapon.
 */
public class Weapon extends OffensiveEquipment{

    /**
     * Instantiates a new Weapon.
     *
     * @param name     the name
     * @param atklevel the atklevel
     */
    public Weapon(String name,int atklevel) {
        super(name, "Weapon", atklevel);

    }

    @Override
    public String toString() {
        return "Spell: " + super.toString();
    }


}
