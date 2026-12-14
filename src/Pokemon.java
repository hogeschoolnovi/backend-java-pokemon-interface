public abstract class Pokemon {
    private final String name;
    private final String type;
    private final int level;
    private int hp;
    private final String food;
    private final String sound;

    public Pokemon(String name, String type, int level, int hp, String food, String sound) {
        this.name = name;
        this.type = type;
        this.level = level;
        this.hp = hp;
        this.food = food;
        this.sound = sound;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public String getFood() {
        return food;
    }

    public String getSound() {
        return sound;
    }

    public void eat() {
        int hpBoost = 20;
        this.hp += hpBoost;
        System.out.println(name + " eats " + food + " and gains " + hpBoost + " HP! (HP: " + this.hp + ")");
    }
}