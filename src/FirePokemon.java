import java.util.Arrays;
import java.util.List;

public class FirePokemon extends Pokemon {
    private final List<String> attacks;
    private final String elementType;

    public FirePokemon(String name, int level, int hp, String food, String sound) {
        super(name, "fire", level, hp, food, sound);
        this.elementType = "fire";
        this.attacks = Arrays.asList("inferno", "pyroBall", "fireLash", "flameThrower");
    }

    public List<String> getAttacks() {
        return attacks;
    }

    public void inferno(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with inferno");
    }

    public void pyroBall(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with pyroBall");
    }

    public void fireLash(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with fireLash");
    }

    public void flameThrower(Pokemon name, Pokemon enemy) {
        System.out.println(name.getName() + " attacks " + enemy.getName() + " with flameThrower");
    }
}
