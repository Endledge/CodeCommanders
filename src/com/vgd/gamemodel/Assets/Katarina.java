package characters;

import java.util.Random;
import characterStats.Character;

public class Katarina extends Character {
    Random r = new Random();

    public Katarina() {
        super("Katarina",15);
    }

    public int baseHp() { 
        return 480; 
    }
    public int baseMana() { 
        return 200; 
    }

    public void skill1(Character enemy) {
        int dmg = r.nextInt(26)+45;
        mana -= 25;
        enemy.hp -= dmg;
        System.out.println(name+" used Shadow Slash "+dmg);
    }

    public void skill2(Character enemy) {
        int dmg = r.nextInt(31)+70;
        mana -= 40;
        enemy.hp -= dmg;
        System.out.println(name+" used Dark Surge "+dmg);
    }

    public void skill3(Character enemy) {
        int dmg = r.nextInt(31)+90;
        mana -= 60;
        enemy.hp -= dmg;
        hp += dmg * 30 / 100;
        System.out.println(name+" used Soul Reaver "+dmg);
    }
}