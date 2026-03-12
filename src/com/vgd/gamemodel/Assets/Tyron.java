package characters;

import java.util.Random;
import characterStats.Character;

public class Tyron extends Character {
    Random r = new Random();

    public Tyron() {
        super("Tyron",15);
    }

    public int baseHp() {
        return 500;
    }

    public int baseMana() {
        return 200;
    }

    public void skill1(Character enemy) {
        int dmg = r.nextInt(21) + 35;
        mana -= 25;
        enemy.hp -= dmg;
        System.out.println(name + " used Precision Strike " + dmg);
    }

    public void skill2(Character enemy) {
        mana -= 40;
        System.out.println(name + " used Energy Guard");
    }

    public void skill3(Character enemy) {
        int dmg = r.nextInt(31) + 75;
        mana -= 60;
        enemy.hp -= dmg;
        System.out.println(name + " used Overdrive Pulse " + dmg);
    }
}
