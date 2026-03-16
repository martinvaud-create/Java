package character;

import equipment.offensive.OffensiveEquipment;
import equipment.offensive.Spell;
import equipment.offensive.Weapon;

/**
 * The type Warrior.
 */
public class Warrior extends Character {

    public Warrior(String name, int hp,int maxhp,int armor,int potion, int atkLevel, Spell offensiveEquipment) {
        super(name, "Warrior", hp, maxhp,armor,potion,atkLevel,offensiveEquipment );
    }

    /**
     * Instantiates a new Warrior.
     *
     * @param name               the name
     * @param offensiveEquipment the offensive equipment
     */
    public Warrior(String name, Weapon offensiveEquipment) {
        super(name, "Warrior", 150, 200,10,0,40, offensiveEquipment);
    }

    @Override
    public String toString() {
        return "Warrior: " + super.toString();


    }
}
