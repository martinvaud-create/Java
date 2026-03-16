package equipment.defensive;

import equipment.Equipment;

/**
 * The type Defensive equipment.
 */
public abstract class DefensiveEquipment extends Equipment {


    private String name;
    private String type;
    private int deflevel;

    /**
     * Instantiates a new Defensive equipment.
     *
     * @param name     the name
     * @param type     the type
     * @param deflevel the deflevel
     */
    public DefensiveEquipment(String name, String type, int deflevel) {
        super(type, deflevel, name); // ordre : type, level, name
        this.name = name;
        this.type = type;
        this.deflevel = deflevel;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    /**
     * Gets deflevel.
     *
     * @return the deflevel
     */
    public int getDeflevel() {
        return deflevel;
    }


    @Override
    public String toString() {
        return "DefensiveEquipment{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", deflevel=" + deflevel +
                '}';
    }
}





