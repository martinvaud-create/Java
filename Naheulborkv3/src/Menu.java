import character.Character;

import java.util.Scanner;

/**
 * The type Menu.
 */
public class Menu {

    private Scanner scanner;

    /**
     * Instantiates a new Menu.
     *
     * @param scanner the scanner
     */
    public Menu(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Main menu boolean.
     *
     * @return the boolean
     */
// Retourne vrai si l'utilisateur demande à quitter le jeu
    public boolean mainMenu() {
        System.out.println("""
                Faites votre choix:
                1 - Nouveau personnage
                2 - Quitter le jeu
                """);

        int input = scanner.nextInt();
        scanner.nextLine();

        switch (input) {
            case 1:
                System.out.println("Salut à toi jeune gredin, alors comme ça tu veux récuperer les statuettes maudites de Tzzor , très bien commence par selectionner la classe de ton héros !");
                return false;

            case 2:
                System.out.println("Salut mon pote !");
                return true;
            default:
                System.out.println("Vous avez rentré n'importe quoi");
                return mainMenu();
        }
    }


    /**
     * Gets name.
     *
     * @return the name
     */


    /**
     * Gets type.
     *
     * @return the type
     */
    public String getType() {
        System.out.println("Faîtes votre choix entre 1.Warrior et 2.Wizard");
        int role = scanner.nextInt();
        scanner.nextLine();
        switch (role) {
            case 1:
                return "Warrior";
            case 2:
                return "Wizard";
            default:
                System.out.println("Vous avez rentré n'importe quoi");
                return getType(); // réessaye
        }


    }

    /**
     * Next string.
     *
     * @param character the character
     * @return the string
     */
    public String next(Character character) {
        System.out.println("1.Lancer la partie | 2.Modifier | 3.Voir stats personnage ");
        int next = scanner.nextInt();
        scanner.nextLine();
        switch (next) {
            case 1:
                return "Lancer la partie";
            case 2:
                return getType();
            case 3:
                System.out.println(character.info()); // appel de la méthode info() de Character
                return next(character); // réaffiche le menu après
            default:
                System.out.println("Vous avez rentré n'importe quoi");


                return "C'est parti";
        }


    }

    public String getName() {
        System.out.println("Entre ton pseudo : ");
        String name = scanner.nextLine();
        System.out.println("Bienvenue à toi !" + name);
        return name;
    }


    /**
     * Show character info.
     *
     * @param character the character
     */
    public void showCharacterInfo(Character character) {
        System.out.println(character.info());
    }



   /* public int getHp() {
        System.out.print("Entrez les HP : ");
        return scanner.nextInt();
    }

    public int getAtkLevel() {
        System.out.print("Entrez le niveau d'attaque : ");
        return scanner.nextInt();
    }*/






}
