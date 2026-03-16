package equipment.offensive;

import equipment.Equipment;

/**
 * The type Offensive equipment.
 */
public abstract class OffensiveEquipment extends Equipment {


    /**
     * Instantiates a new Offensive equipment.
     *
     * @param name     the name
     * @param type     the type
     * @param atklevel the atklevel
     */
    public OffensiveEquipment(String name, String type, int atklevel) {
        super(type, atklevel, name); // ordre : type, level, name
        this.name = name;
        this.type = type;
        this.Atklevel = atklevel;
    }

    private String name;

    public String getType() {
        return type;
    }

    /**
     * Gets atklevel.
     *
     * @return the atklevel
     */
    public int getAtklevel() {
        return Atklevel;
    }

    public String getName() {
        return name;
    }

    private int Atklevel;
   private String type;

    @Override
    public String toString() {
        return "OffensiveEquipment{" +
                "name='" + name + '\'' +
                ", atklevel=" + Atklevel +
                ", type='" + type + '\'' +
                '}';
    }
}
