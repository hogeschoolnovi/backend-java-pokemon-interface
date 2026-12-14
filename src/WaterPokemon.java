import java.util.Arrays;
import java.util.List;

public class WaterPokemon extends Pokemon {
    private final List<String> attacks;

    public WaterPokemon(String name, int level, int hp, String food, String sound) {
        super(name, "water", level, hp, food, sound);
        this.attacks = Arrays.asList("surf", "hydroPump", "hydroCanon", "rainDance");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    private int calculateDamage(int baseDamage, Pokemon enemy) {
        String enemyType = enemy.getType().toLowerCase();
        if (enemyType.equals("fire")) {
            return (int) (baseDamage * 1.5);
        }
        if (enemyType.equals("grass") || enemyType.equals("water")) {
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

    public void surf(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "surf", 25);
    }

    public void hydroPump(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "hydroPump", 35);
    }

    public void hydroCanon(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "hydroCanon", 40);
    }

    public void rainDance(Pokemon name, Pokemon enemy) {
        int heal = 15;
        name.setHp(name.getHp() + heal);
        System.out.println(name.getName() + " uses rainDance! It starts raining, boosting water power and restoring "
                + heal + " HP to " + name.getName() + " (" + name.getName() + " HP: " + name.getHp() + ")");
        applyDamage(name, enemy, "rainDance", 15);
    }
}