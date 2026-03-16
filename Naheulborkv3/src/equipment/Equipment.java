package equipment;

/**
 * The type Equipment.
 */
public class Equipment {

    private String type;
    private int level;

    /**
     * Instantiates a new Equipment.
     *
     * @param type  the type
     * @param level the level
     * @param name  the name
     */
    public Equipment(String type, int level, String name) {
        this.type = type;
        this.level = level;
        this.name = name;
    }

    private String name;

    /**
     * Gets type.
     *
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * Gets level.
     *
     * @return the level
     */
    public int getLevel() {
        return level;
    }

    /**
     * Gets name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }
}
