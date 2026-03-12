package characters;

import java.util.Random;
import characterStats.Character;

public class Alyana extends Character {
    Random r = new Random();

    public Alyana() {
        super("Alyana",20);
    }

    public int baseHp() { 
        return 500; 
    }
    public int baseMana() { 
        return 220; 
    }

    public void skill1(Character enemy) {
        int dmg = r.nextInt(26)+40;
        mana -= 25;
        enemy.hp -= dmg;
        System.out.println(name+" used Light Spear "+dmg);
    }

    public void skill2(Character enemy) {
        int heal = r.nextInt(31)+70;
        mana -= 40;
        hp += heal;
        System.out.println(name+" used Radiant Blessing healing "+heal);
    }

    public void skill3(Character enemy) {
        int dmg = r.nextInt(31)+75;
        mana -= 60;
        enemy.hp -= dmg;
        hp += dmg * 25 / 100;
        System.out.println(name+" used Divine Retribution "+dmg);
    }
}