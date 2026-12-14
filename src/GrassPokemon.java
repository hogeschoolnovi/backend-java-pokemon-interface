import java.util.Arrays;
import java.util.List;

public class GrassPokemon extends Pokemon {
    private final List<String> attacks;

    public GrassPokemon(String name, int level, int hp, String food, String sound) {
        super(name, "grass", level, hp, food, sound);
        this.attacks = Arrays.asList("leafStorm", "solarBeam", "leechSeed", "leaveBlade");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    private int calculateDamage(int baseDamage, Pokemon enemy) {
        String enemyType = enemy.getType().toLowerCase();
        if (enemyType.equals("water")) {
            return (int) (baseDamage * 1.5);
        }
        if (enemyType.equals("fire") || enemyType.equals("grass")) {
            return (int) (baseDamage * 0.5);
        }
        return baseDamage;
    }

    private void applyDamage(Pokemon name, Pokemon enemy, String attackName, int baseDamage) {
        int damage = calculateDamage(baseDamage, enemy);
        enemy.setHp(Math.max(0, enemy.getHp() - damage));
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with " + attackName
                + " for " + damage + " damage! (" + enemy.getName() + " HP: " + enemy.getHp() + ")");
    }

    public void leafStorm(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "leafStorm", 35);
    }

    public void solarBeam(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "solarBeam", 40);
    }

    public void leechSeed(Pokemon name, Pokemon enemy) {
        int damage = calculateDamage(20, enemy);
        enemy.setHp(Math.max(0, enemy.getHp() - damage));
        int drainHeal = Math.max(5, damage / 2);
        name.setHp(name.getHp() + drainHeal);
        System.out.println(name.getName() + " uses leechSeed on " + enemy.getName() + " for " + damage
                + " damage and drains " + drainHeal + " HP! (" + enemy.getName() + " HP: " + enemy.getHp()
                + ", " + name.getName() + " HP: " + name.getHp() + ")");
    }

    public void leaveBlade(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "leaveBlade", 25);
    }
}