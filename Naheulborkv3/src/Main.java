import Cases.Monstres.Gobelin;
import character.Warrior;
import character.Wizard;
import equipment.offensive.Spell;

import Cases.Cases;
import Cases.Monstres.Monstre;
import Cases.Bouclier;
import Cases.Arme;
import character.Character;

import java.util.Scanner;

/**
 * The type Main.
 */
public class Main {

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        System.out.println("Bienvenue dans la terrible aventure des statuettes maudites de Tzzor ! ");
        Scanner scanner = new Scanner(System.in);

        Game game = new Game(new Menu(scanner), new Dice(), scanner);


        game.startGame();

        Wizard joueur = new Wizard( "Moi", 100, 200,10,0,30, null);
        Gobelin ennemi = new Gobelin("Gob1","un petit gobelin", 25,5);

       Combat.interaction(joueur, ennemi);

    }
}
