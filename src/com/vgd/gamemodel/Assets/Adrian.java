package characters;

import java.util.Random;
import characterStats.Character;

public class Adrian extends Character {
    Random r = new Random();

    public Adrian() {
        super("Adrian",15);
    }

    public int baseHp() { 
        return 500; 
    }
    public int baseMana() { 
        return 180; 
    }

    public void skill1(Character enemy) {
        int dmg = r.nextInt(21)+40;
        mana -= 25;
        enemy.hp -= dmg;
        System.out.println(name+" used Abyss Slash "+dmg);
    }

    public void skill2(Character enemy) {
        int dmg = r.nextInt(31)+65;
        mana -= 35;
        enemy.hp -= dmg;
        System.out.println(name+" used Void Rend "+dmg);
    }

    public void skill3(Character enemy) {
        int dmg = r.nextInt(31)+90;
        mana -= 55;
        enemy.hp -= dmg;
        System.out.println(name+" used Oblivion Edge "+dmg);
    }
}