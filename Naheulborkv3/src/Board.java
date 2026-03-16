import Cases.Arme;
import Cases.Bouclier;
import Cases.Potion;
import Cases.Monstres.Drake;
import Cases.Monstres.Gobelin;
import Cases.Monstres.Monstre;
import Cases.Monstres.Ogre;
import character.Warrior;
import character.Wizard;
import Cases.Cases;
import character.Character;

import java.util.Random;

import static java.lang.Math.random;

/**
 * The type Board.
 */
public class Board {
// Déclare la classe publique "Board" (le plateau de jeu)

    private Cases[] board;
    // Tableau de cases — chaque case peut contenir n'importe quel objet
    // (un personnage, une pièce, null si vide...)

    private int characterPosition;     // Mémorise la position actuelle du personnage (index dans le tableau)    // Vaut 0 par défaut (Java initialise les int à 0)


    /**
     * Instantiates a new Board.
     *
     * @param size the size
     */
    public Board(int size) {   // Constructeur : appelé quand on fait "new Board(64)" par exemple

        board = new Cases[64];    // Crée le tableau avec "size" cases, toutes à null au départ


    }

    /**
     * Gets tile.
     *
     * @param pos the pos
     * @return the tile
     */
    public Cases getTile(int pos) {    // Getter : retourne ce qui se trouve à la case numéro "pos"

        return board[pos];
    }
public int getCharacterPosition() {
        return characterPosition;
}

    public Object getCurrentTile() {
        return board[characterPosition];
    }

    /**
     * Sets tile.
     *
     * @param pos  the pos
     * @param tile the tile
     */
    public void setTile(int pos, Cases tile) {  // Setter : place l'objet "tile" sur la case numéro "pos"

        board[pos] = tile;


    }


    public  void initialiserPlateau() {
        Random random = new Random();

        for (int i = 1; i < board.length; i++) {
            int tirage = random.nextInt(7);

            if (tirage == 0) {
                Random random1 = new Random();
                int tirageSword = random1.nextInt(50);
                if (tirageSword < 20) {
                    board[i] = new Arme("Sword", "Ceci est un bonus ", 5);
                }


            } else if (tirage == 1) {
                Random random2 = new Random();
                int tirageOgre = random2.nextInt(80);
                if (tirageOgre < 35) {
                    board[i] = new Ogre("Ogre", "Un gros méchant", 80, 20);

                }

            } else if (tirage == 2) {
                Random random3 = new Random();

                int tirageGobelin = random3.nextInt(40);
                if (tirageGobelin < 30) {
                    board[i] = new Gobelin("Gobelin", "Un petit méchant", 40, 8);
                }
            } else if (tirage == 3) {

                Random random4 = new Random();
                int tirageDrake = random4.nextInt(100);
                if (tirageDrake < 15) {
                    board[i] = new Drake("Drake", "Juste le boss", 35, 200);
                }

            } else if (tirage == 4) {

                Random random5 = new Random();
                int tirageShield = random5.nextInt(40);
                if (tirageShield < 20)
                    board[i] = new Bouclier("Shield", "Un peu de protection", 5);
            }
            else if (tirage == 5) {

                Random random6 = new Random();
                int tiragePotion = random6.nextInt(50);
                if (tiragePotion < 25)
                    board[i] = new Potion("Une popo", "Du heal !", 20);
            }

            else {


                board[i] = null; // case vide

            }

        }


    }

    // Déplace le personnage de "move" cases vers l'avant
// "move" = nombre de cases à avancer, "perso" = le personnage qui se déplace




    public void moveCharacter(int move, character.Character perso) {

        // 1. Mémorise l'objet (le personnage) qui se trouve sur la case actuelle
        //    avant de la vider
        Cases character = getTile(characterPosition);


        // 2. Vide la case actuelle (le personnage la quitte)
        setTile(characterPosition, null);

        // 3. Calcule la nouvelle position en ajoutant le déplacement
        //    ex: position=3, move=2 → nouvelle position = 5
        characterPosition += move;

        // 4. Sécurité : si on dépasse la fin du plateau,
        //    on se bloque sur la dernière case (board.length - 1)
        //    ex: plateau de 10 cases, position=12 → forcée à 9


        try {
            if (characterPosition >= board.length) {
                characterPosition = board.length -1;
                System.out.println("ok");


            }

        }
        catch (NullPointerException e) {
            System.out.println("Erreur");

        }




        Cases caseContenu = board[characterPosition];  // Récupère ce qu'il y a sur la case d'arrivée AVANT d'y poser le personnage
        /*lit ce qu'il y a sur la case d'arrivée*/
        setTile(characterPosition, character); // Pose le personnage sur la case d'arrivée
        System.out.println("Tu es à la case : " + characterPosition); // Affiche la position actuelle


        if (caseContenu != null) {
            caseContenu.action(perso);
        } else {
            System.out.println("Case vide, rien ne se passe.");
        }

        /*if (caseContenu instanceof Bouclier bouclier) {
            System.out.println("🛡️ Tu tombes sur un bouclier !");
        }
        else if (caseContenu instanceof Gobelin gobelin) {
            System.out.println("C'est un gobelin !");
                    }
        else if (caseContenu instanceof Drake drake) {
            System.out.println("C'est un drake !");
        }
        else if (caseContenu instanceof Ogre ogre) {
            System.out.println("C'est un ogre !");

        }
        else if (caseContenu instanceof Arme arme) {
            System.out.println("C'est un arme !");

        }*/


    }
    public void print() {      // Affiche le plateau dans la console


        for (int i = 0; i < board.length; i++) {   // Parcourt toutes les cases une par une


            if (board[i] == null) {    // Case vide → affiche un point
                System.out.print("☐");
            } else if (board[i] instanceof Gobelin) {  // Case occupée → affiche l'objet (appelle son toString())
                System.out.print("\uD83D\uDC38");
            } else if (board[i] instanceof Ogre) {  // Case occupée → affiche l'objet (appelle son toString())
                System.out.print("\uD83E\uDDDF\u200D♂\uFE0F");
            } else if (board[i] instanceof Bouclier) {  // Case occupée → affiche l'objet (appelle son toString())
                System.out.print("\uD83D\uDEE1\uFE0F");
            } else if (board[i] instanceof Arme) {  // Case occupée → affiche l'objet (appelle son toString())
                System.out.print("⛏\uFE0F");
            }
                else if (board[i] instanceof Potion) {  // Case occupée → affiche l'objet (appelle son toString())
                    System.out.print("\uD83E\uDDEA");

            } else if (board[i] instanceof Drake) {  // Case occupée → affiche l'objet (appelle son toString())
                System.out.print("\uD83D\uDC26\u200D\uD83D\uDD25");
            }
            if (i == board.length - 1) {
                System.out.print("\uD83C\uDFC6");

            }
        }
        System.out.println();   // Retour à la ligne après avoir affiché toutes les cases

    }
}