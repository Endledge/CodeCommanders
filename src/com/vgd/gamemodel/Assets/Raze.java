package characters;

import java.util.Random;
import characterStats.Character;

public class Raze extends Character {
    Random r = new Random();

    public Raze() {
        super("Raze",10);
    }

    public int baseHp() { 
        return 520; 
    }
    public int baseMana() { 
        return 160; 
    }

    public void skill1(Character enemy) {
        int dmg = r.nextInt(26)+45;
        mana -= 25;
        enemy.hp -= dmg;
        System.out.println(name+" used Flame Cleave "+dmg);
    }

    public void skill2(Character enemy) {
        int dmg = r.nextInt(31)+70;
        mana -= 35;
        enemy.hp -= dmg;
        System.out.println(name+" used Scorch Rush "+dmg);
    }

    public void skill3(Character enemy) {
        int dmg = r.nextInt(31)+95;
        mana -= 60;
        enemy.hp -= dmg;
        System.out.println(name+" used Cataclysm Blaze "+dmg);
    }
}
