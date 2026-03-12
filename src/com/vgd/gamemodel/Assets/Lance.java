package characters;

import java.util.Random;
import characterStats.Character;

public class Lance extends Character {
    Random r = new Random();

    public Lance() {
        super("Lance",20);
    }

    public int baseHp() { 
        return 520; 
    }
    public int baseMana() { 
        return 200; 
    }

    public void skill1(Character enemy) {
        int dmg = r.nextInt(21)+35;
        mana -= 25;
        enemy.hp -= dmg;
        System.out.println(name+" used Holy Nova Smash "+dmg);
    }

    public void skill2(Character enemy) {
        mana -= 35;
        System.out.println(name+" used Light Pillar");
    }

    public void skill3(Character enemy) {
        int dmg = r.nextInt(31)+80;
        mana -= 65;
        enemy.hp -= dmg;
        System.out.println(name+" used Supernova Strike "+dmg);
    }
}