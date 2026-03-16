package Cases;

import Cases.Monstres.Drake;
import Cases.Monstres.Gobelin;
import Cases.Monstres.Ogre;
import character.Character;

import java.util.Random;

/**
 * The type Cases.
 */
public abstract class Cases {

    private int position ;
    private String nom ;
    private String description;

    public Cases(String name, String description ) {
        this.position = position;
        this.nom = name;
        this.description = description;
    }
        /**
     * Gets position.
     *
     * @return the position
     */
    public int getPosition() {
        return position;
    }

    /**
     * Gets nom.
     *
     * @return the nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Gets description.
     *
     * @return the description
     */
    public String getDescription() {
        return description;
    }





    public abstract void action(Character character);



    public String toString() {
        return "Cases{" +
                "position=" + position +
                ", nom='" + nom + '\'' +
                ", description='" + description + '\'' +
                '}';
    }


}
