package Cases.Monstres;

/**
 * The type Drake.
 */
public class Drake extends Monstre{


    private int viebonus;


    /**
     * Gets viebonus.
     *
     * @return the viebonus
     */
    public int getViebonus() {
        return viebonus;
    }


    /**
     * Instantiates a new Drake.
     *

     * @param nom         the nom
     * @param description the description
     * @param attaque     the attaque
     * @param viebonus    the viebonus
     */
    public Drake( String nom, String description, int attaque, int viebonus) {
        super( "Onyxia", "Un GigaBoss ", 100,35);
        this.viebonus = viebonus;
    }


    @Override
    public String toString() {
        return "Drake{" +
                "viebonus=" + viebonus +
                '}';
    }


}
