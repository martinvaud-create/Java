package Cases.Monstres;

/**
 * The type Gobelin.
 */
public class Gobelin extends Monstre{


    /**
     * Instantiates a new Gobelin.
     *

     * @param nom         the nom
     * @param description the description
     * @param vie         the vie
     * @param attaque     the attaque
     */
    public Gobelin( String nom, String description,int vie, int attaque ) {

        super( "Gobelin", " Un gobelin crasseux !",30, 6);
    }

    @Override
    public String toString() {
        return "Gobelin{" +
                "attaque=" + getAttaque() +

                '}';
    }
}
