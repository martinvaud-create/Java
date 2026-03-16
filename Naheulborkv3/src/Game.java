import Cases.Arme;
import Cases.Cases;
import character.Character;
import character.Warrior;
import character.Wizard;
import equipment.offensive.OffensiveEquipment;
import equipment.offensive.Spell;
import equipment.offensive.Weapon;



import java.util.Scanner;

/**
 * The type Game.
 */
public class Game {

    private Menu menu;
    private Dice dice;
    private Board board;
    private Character character;
    private Scanner scanner;

    /**
     * Instantiates a new Game.
     *
     * @param menu    the menu
     * @param dice    the dice
     * @param scanner the scanner
     */
    public Game(Menu menu, Dice dice, Scanner scanner) {
        this.menu = menu;
        this.dice = dice;
        this.scanner = scanner;
    }

    /**
     * Start game.
     */
    public void startGame() {
        while (!menu.mainMenu()) {
            String type = menu.getType();
            String name = menu.getName();
            initGame(type, name);
            String info = menu.next(character);

            while (!checkWin()) {
                loop();
            }
            board.print();
            System.out.println("On a gagné !");
        }
    }

    /**
     * Init game.
     *
     * @param type the type
     * @param name the name
     */
    public void initGame(String type, String name) {

        board = new Board(64);
        board.initialiserPlateau();


        if (type.equals("Warrior")) {
            Weapon offensiveEquipment = new Weapon("Sword", 50);
            character = new Warrior(name, offensiveEquipment); // ✅ Warrior avec Weapon
        } else {

            Spell offensiveEquipment = new Spell("Fireball", 30);
            character = new Wizard(name/*hp, atkLevel*/, offensiveEquipment); // ✅ Wizard avec Spell
        }
      /*  board.setTile(0, Cases);*/

    }


    /**
     * Loop.
     */
    public void loop() {

        if (character.getHp() <=0 ){
                System.out.println("C'est fini tu es mourrut l'ane !");
                System.exit(0);

        }

        board.print();

        System.out.println(" Tu as : " + character.getHp() + "/" + character.getMaxHp() + " PV "
                + " | Armure: " + character.getArmor()
                + " | Attaque: " + character.getAtkLevel()
                + " | Potions : "+ character.getPotion());




        int roll = dice.roll(6);
        board.moveCharacter(roll , character);






        this.scanner.nextLine();
        System.out.println("🎲 Ton jet de dés est de " + roll);

        // 👇 Regarder la case actuelle et déclencher l'interaction
    }


    /**
     * Check win boolean.
     *
     * @return the boolean
     */
    public boolean checkWin() {
        return board.getCharacterPosition() == 63;
    }



}

