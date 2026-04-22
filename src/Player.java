public class Player extends Character {
    private int level;
    private int experience;

    public Player(String name, int health, int mana, int strength, int defense, String weapon, int level, int experience) {
        super(name, health, mana, strength, defense, weapon);
        this.level = level;
        this.experience = experience;
    }

    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public void gainExperience(int xp) {
        this.experience += xp;
        if (this.experience >= 100) {
            this.level++;
            this.experience = 0;
            this.levelUp();
            System.out.println(this.getName() + " subiu para o nível " + this.level + "!");
        }
    }

    @Override
    public String toString() {
        return "Player - " + super.toString() + ", Level=" + level + ", XP=" + experience;
    }
}

