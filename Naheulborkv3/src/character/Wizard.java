package character;

import equipment.offensive.Spell;

/**
 * The type Wizard.
 */
public class Wizard extends Character {

    /**
     * Instantiates a new Wizard.
     *
     * @param name               the name
     * @param hp                 the hp
     * @param atkLevel           the atk level
     * @param offensiveEquipment the offensive equipment
     */
    public Wizard(String name, int hp,int maxhp,int armor,int potion, int atkLevel, Spell offensiveEquipment) {
        super(name, "Warrior", hp, maxhp,armor,potion,atkLevel,offensiveEquipment);
    }

    /**
     * Instantiates a new Wizard.
     *
     * @param name               the name
     * @param offensiveEquipment the offensive equipment
     */
    public Wizard(String name, Spell offensiveEquipment) {
        super(name, "Wizard", 150, 200,10,0,20, offensiveEquipment); // valeurs par défaut pour hp et atkLevel
    }

    @Override
    public String toString() {
        return "Wizard: \uD83D\uDE08" + super.toString();
    }
}