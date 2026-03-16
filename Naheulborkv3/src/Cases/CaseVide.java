package Cases;

import java.util.Scanner;
import character.Character;

/**
 * The type Case vide.
 */
public class CaseVide  extends  Cases{

    /**
     * Instantiates a new Case vide.
     *

     * @param nom         the nom
     * @param description the description
     */
    public CaseVide( String nom, String description) {
        super(nom, description);
    }

    @Override

    public void action(Character character) {

        System.out.println("Case Vide");
    }


    public String toString() {
        return "CaseVide{" +
                "position=" + getPosition() +
                ", nom='" + getNom() + '\'' +
                ", description='" + getDescription() + '\'' +
                '}';
    }
}
