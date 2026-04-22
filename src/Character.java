public abstract class Character implements Cloneable {
    private String name;
    private int health;
    private int mana;
    private int strength;
    private int defense;
    private String weapon;

    public Character(String name, int health, int mana, int strength, int defense, String weapon) {
        this.name = name;
        this.health = health;
        this.mana = mana;
        this.strength = strength;
        this.defense = defense;
        this.weapon = weapon;
    }

    @Override
    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void takeDamage(int damage) {
        int actualDamage = Math.max(0, damage - this.defense / 2);
        this.health -= actualDamage;
        System.out.println(this.name + " recebeu " + actualDamage + " de dano. HP: " + this.health);
    }

    public void levelUp() {
        this.health += 10;
        this.strength += 5;
        this.defense += 3;
        this.mana += 20;
    }

    public void changeWeapon(String newWeapon) {
        this.weapon = newWeapon;
    }

    @Override
    public String toString() {
        return name + " {" +
                "HP=" + health +
                ", Mana=" + mana +
                ", STR=" + strength +
                ", DEF=" + defense +
                ", Weapon='" + weapon + '\'' +
                '}';
    }

    // Getters
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMana() { return mana; }
    public int getStrength() { return strength; }
    public int getDefense() { return defense; }
    public String getWeapon() { return weapon; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setHealth(int health) { this.health = health; }
    public void setMana(int mana) { this.mana = mana; }
    public void setStrength(int strength) { this.strength = strength; }
    public void setDefense(int defense) { this.defense = defense; }
    public void setWeapon(String weapon) { this.weapon = weapon; }
}

