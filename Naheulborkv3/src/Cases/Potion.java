package Cases;
import character.Character;
public class Potion extends  Cases{


    private int vie;

    public Potion(String name, String description, int hp) {
        super(name, description);
        this.vie = hp;
    }


    public void action(Character character) {
        if (character.getHp() == character.getMaxHp()) {
            System.out.println("💊 Tu ramasses " + getNom() + " ! Mais tu es déjà à plein de vie !");
            return;
        }
        character.addVie(this.vie);
        System.out.println("💊 Tu ramasses " + getNom() + " ! +" + vie + " en hp !");
    }



    @Override
    public String toString() {
        return "Potion{" +
                "vie=" + vie +
                '}';
    }

    public int getVie() {
        return vie;
    }
}
