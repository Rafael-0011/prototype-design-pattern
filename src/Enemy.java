public class Enemy extends Character {
    private String type;
    private int experience;

    public Enemy(String name, int health, int mana, int strength, int defense, String weapon, String type, int experience) {
        super(name, health, mana, strength, defense, weapon);
        this.type = type;
        this.experience = experience;
    }

    public String getType() {
        return type;
    }

    public int getExperience() {
        return experience;
    }

    @Override
    public String toString() {
        return "Enemy - " + super.toString() + ", Type='" + type + "', XP=" + experience;
    }
}

