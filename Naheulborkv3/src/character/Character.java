package character;

import equipment.offensive.OffensiveEquipment;
import equipment.offensive.Spell;
import equipment.offensive.Weapon;

/**
 * The type Character.
 */
public abstract class Character {

    private String name;
    private String type;
    private int hp;
    private int maxHp;
    private int armor = 0;
    private int potion = 0;
    private int maxPotion = 0;
    private int atkLevel;

    private OffensiveEquipment offensiveEquipment;



    /**
     * Instantiates a new Character.
     *
     * @param name               the name
     * @param type               the type
     * @param hp                 the hp
     * @param atkLevel           the atk level
     * @param offensiveEquipment the offensive equipment
     */
    public Character(String name, String type, int hp,int maxHp,int armor,int potion, int atkLevel, OffensiveEquipment offensiveEquipment) {
        this.name = name;
        this.type = type;
        this.hp = hp;
        this.maxHp = hp;
        this.armor = 0;
        this.potion = 0;
        this.atkLevel = atkLevel;
        this.offensiveEquipment = offensiveEquipment;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets type.
     *
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * Gets hp.
     *
     * @return the hp
     */
    public int getHp() {
        return hp;
    }

    /**
     * Gets atk level.
     *
     * @return the atk level
     */
    public int getMaxHp() {
        return maxHp;
    }

    public int getArmor() {
        return armor;
    }

    public int getPotion() {
        return potion;
    }

    public void setPotion(int potion) {
        this.potion = potion;
        if(this.hp < this.maxHp){
            this.hp += potion;
            if(this.hp > this.maxHp){
                this.hp = this.maxHp;
            }
        }
    }

    public int getMaxPotion() {
        return maxPotion;
    }

    public void addAtkLevel(int value) {
        this.atkLevel += value;
    }
    public void takeDamage(int degats) {
        int degatsReels = degats - this.armor; // l'armor absorbe les dégâts
        if (degatsReels < 0) degatsReels = 0;  // on ne peut pas gagner des HP

        this.hp -= degatsReels;

        if (this.hp < 0) this.hp = 0; // on ne passe pas en négatif

        System.out.println("💥 " + name + " subit " + degatsReels + " dégâts ! (HP : " + this.hp + "/" + this.maxHp + ")");
    }

    public void addArmor(int armorValue) {
        this.armor += armorValue;
    }

    public void addPotion(int potionValue) {
        this.potion += potionValue;
    }
    public int getAtkLevel() {
        return atkLevel;
    }

public void addVie(int hp){this.hp += hp;}

    public void setHp(int hp)
    {
        this.hp = hp;
        if(this.hp > this.maxHp){
            this.hp = this.maxHp;
        }
    }



    public OffensiveEquipment getOffensiveEquipment() {
        return offensiveEquipment;
    }

    @Override
    public String toString() {
        return "";
    }

    /**
     * Info string.
     *
     * @return the string
     */
    public  String info() {
        return "Personnage : {" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", hp=" + hp +
                ", atkLevel=" + atkLevel +
                ", offensiveEquipment=" + offensiveEquipment +
                '}';
    }



}
