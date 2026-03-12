package characters;

import java.util.Random;
import characterStats.Character;

public class Clark extends Character {
    Random r = new Random();

    public Clark() {
        super("Clark",20);
    }

    public int baseHp() { 
        return 500; 
    }
    public int baseMana() { 
        return 220; 
    }

    public void skill1(Character enemy) {
        int dmg = r.nextInt(21)+35;
        mana -= 25;
        enemy.hp -= dmg;
        System.out.println(name+" used Elemental Strike "+dmg);
    }

    public void skill2(Character enemy) {
        int dmg = r.nextInt(31)+70;
        mana -= 50;
        enemy.hp -= dmg;
        System.out.println(name+" used Elemental Burst "+dmg);
    }

    public void skill3(Character enemy) {
        mana -= 40;
        System.out.println(name+" used Hydro Guard");
    }
}