import java.util.Arrays;
import java.util.List;

public class ElectricPokemon extends Pokemon {
    private final List<String> attacks;

    public ElectricPokemon(String name, int level, int hp, String food, String sound) {
        super(name, "electric", level, hp, food, sound);
        this.attacks = Arrays.asList("thunderPunch", "electroBall", "thunder", "voltTackle");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    private int calculateDamage(int baseDamage, Pokemon enemy) {
        String enemyType = enemy.getType().toLowerCase();
        if (enemyType.equals("water")) {
            return (int) (baseDamage * 1.5);
        }
        if (enemyType.equals("grass") || enemyType.equals("electric")) {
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

    public void thunderPunch(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "thunderPunch", 25);
    }

    public void electroBall(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "electroBall", 30);
    }

    public void thunder(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "thunder", 45);
    }

    public void voltTackle(Pokemon name, Pokemon enemy) {
        applyDamage(name, enemy, "voltTackle", 35);
    }
}