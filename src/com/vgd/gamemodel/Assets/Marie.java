package characters;

import java.util.Random;
import characterStats.Character;

public class Marie extends Character {
    Random r = new Random();

    public Marie() {
        super("Marie",15);
    }

    public int baseHp() { 
        return 500; 
    }
    public int baseMana() { 
        return 200; 
    }

    public void skill1(Character enemy) {
        int dmg = r.nextInt(21)+40;
        mana -= 25;
        enemy.hp -= dmg;
        System.out.println(name+" used Arcane Bolt "+dmg);
    }

    public void skill2(Character enemy) {
        int dmg = r.nextInt(21)+45;
        mana -= 35;
        enemy.hp -= dmg;
        enemy.mana -= 20;
        System.out.println(name+" used Mana Burn "+dmg);
    }

    public void skill3(Character enemy) {
        int dmg = r.nextInt(31)+80;
        mana -= 60;
        enemy.hp -= dmg;
        System.out.println(name+" used Tempest Surge "+dmg);
    }
}
