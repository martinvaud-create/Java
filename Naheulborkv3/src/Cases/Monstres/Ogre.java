package Cases.Monstres;

/**
 * The type Ogre.
 */
public class Ogre extends Monstre{


    /**
     * Instantiates a new Ogre.
     *

     * @param nom         the nom
     * @param description the description
     * @param vie         the vie
     * @param attaque     the attaque
     */
    public Ogre( String nom, String description,int vie, int attaque) {
        super( "Ogre", " Un ogre puant ",80, 20);
    }

     @Override
    public String toString() {
        return "Ogre{" +
                "attaque=" + getAttaque() +
                '}';
    }

}
