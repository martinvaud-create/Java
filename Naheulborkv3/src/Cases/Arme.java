package Cases;

import character.Character ;

/**
 * The type Arme.
 */
public class Arme extends  Cases{

    private final int attaque;


    /**
     * Instantiates a new Arme.
     *

     * @param nom         the nom
     * @param description the description
     * @param attaque     the attaque
     */
    public Arme(String nom,String description,int attaque) {
        super("Sword"," Un peu d'aide ! ");
        this.attaque = attaque;
    }

    /**
     * Gets attaque.
     *
     * @return the attaque
     */
    public int getAttaque() {
        return attaque;
    }

    @Override
    public void action(Character character) {
        character.addAtkLevel(this.attaque);
        System.out.println("⚔️ Tu ramasses " + getNom() + " ! +" + attaque + " en attaque !");
    }
    public String toString() {
        return "Arme{" +
                "Cet objet te rapporte = " + attaque +
                '}';
    }
}
