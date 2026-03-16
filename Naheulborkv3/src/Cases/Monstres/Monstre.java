package Cases.Monstres;

import Cases.Cases;
import character.Character;

import java.util.Scanner;


/**
 * The type Monstre.
 */
public abstract class Monstre extends Cases {

    private int vie;
    private int attaque;

    public Monstre( String nom, String description, int vie,int attaque) {
        super(nom, description);
        this.vie = vie;
        this.attaque = attaque;
    }

    /**
     * Gets vie.
     *
     * @return the vie
     */
    public int getVie() {
        return vie;
    }


    public void setVie(int vie) {
        this.vie = vie;
    }

    public int getAttaque() {
        return attaque;
    }





    public static final String ROUGE = "\u001B[31m";
    public static final String RESET = "\u001B[0m";
    public void action(Character character) {
        System.out.println(  "Tu tombes sur un monstre ! 👹 " +   getDescription() + " avec " + ROUGE  + getVie() + " HP " + RESET + "et " + ROUGE + getAttaque() + " ATK " + RESET);



        System.out.println("Que veux tu faire ? 1. Attaquer 2. Fuir 3. Se soigner (si tu as une potion) ");
        Scanner scanner = new Scanner(System.in);
        int choix = scanner.nextInt();
        scanner.nextLine();
        switch (choix) {
            case 1 -> {
                System.out.println("Tu attaques le monstre !" + getNom());
                this.vie -= character.getAtkLevel();
               /* character.takeDamage(this.attaque);*/
                if (this.vie > 0) {
                    System.out.println("Le monstre attaque en retour !");
                    character.takeDamage(this.attaque);

                    action(character);


                } else {
                    System.out.println("Tu as vaincu le monstre !");
                }
            }
            case 2 -> System.out.println("Tu fuis le combat !");
            default -> {
                System.out.println("Choix invalide, le monstre attaque à nouveau !");
                action(character);
            }
            case 3 -> {
                if (character.getPotion() > 0) {
                    character.setPotion(1);
                    System.out.println("Tu utilises une potion de soin ! Tu récupères des points de vie.");
                    action(character);
                } else {
                    System.out.println("Tu n'as pas de potions ! Le monstre attaque à nouveau !");
                    action(character);
                }
            }
        }




        if (character.getHp() <= 0) {
            System.out.println("💀 " + character.getName() + " est mort !");
        }
    }

    public String toString() {
        return "Monstre{" +
                "nom=" + getNom()+
                "vie=" + vie +
                ", attaque=" + attaque +
                '}';
    }





}
