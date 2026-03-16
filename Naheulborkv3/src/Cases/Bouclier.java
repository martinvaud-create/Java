package Cases;

import character.Character;
/**
 * The type Bouclier.
 */
public class Bouclier extends  Cases{


    private int defense;

    public Bouclier(String nom,String description,int defense) {
        super(" Un shield "," Pour souffrir plus longtemps !");
        this.defense = defense;
    }

    public int getDefense()
    {
        return defense;
    }

    @Override

    public void action(Character character) {
        character.addArmor(this.defense);
        System.out.println("🛡️ Tu ramasses " + getNom() + " ! +" + defense + " en armor !");
    }
    public String toString() {
        return "Bouclier{" +
                 getNom() +
                 getDescription() +
                 defense +
                '}';
    }
}
