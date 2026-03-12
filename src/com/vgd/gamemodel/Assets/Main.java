package main;

import characterStats.Character;
import characters.*;
import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Random r = new Random();

    static Character chooseCharacter() {

        System.out.println("Choose Character");
        System.out.println("1 Tyron");
        System.out.println("2 Lance");
        System.out.println("3 Adrian");
        System.out.println("4 Clark");
        System.out.println("5 Raze");
        System.out.println("6 Marie");
        System.out.println("7 Alyana");
        System.out.println("8 Katarina");

        int c = sc.nextInt();

        if(c==1) {
            return new Tyron();
        }
        if(c==2) {
            return new Lance();
        }
        if(c==3) {
            return new Adrian();
        }
        if(c==4) {
            return new Clark();
        }
        if(c==5) {
            return new Raze();
        }
        if(c==6) {
            return new Marie();
        }
        if(c==7) {
            return new Alyana();
        }
        if(c==8) {
            return new Katarina();
        }

        System.out.println("Invalid choice, defaulting to Tyron.");
        return new Tyron();
    }

    static void playerTurn(Character a, Character b) {

        a.gainMana();

        System.out.println("\n"+a.name+" HP:"+a.hp+" Mana:"+a.mana);
        System.out.println("1 Skill1");
        System.out.println("2 Skill2");
        System.out.println("3 Skill3");

        int move = sc.nextInt();

        if(move==1) {
            a.skill1(b);
        }
        if(move==2) {
            a.skill2(b);
        }
        if(move==3) {
            a.skill3(b);
        }
    }

    static void aiTurn(Character a, Character b) {

        a.gainMana();

        int move = r.nextInt(3)+1;

        if(move==1) {
            a.skill1(b);
        }
        if(move==2) {
            a.skill2(b);
        }
        if(move==3) {
            a.skill3(b);
        }
    }

    static boolean battle(Character p1, Character p2, boolean vsAI) {

        while(p1.alive() && p2.alive()) {

            playerTurn(p1,p2);

            if(!p2.alive()) break;

            if(vsAI) {
                aiTurn(p2,p1);
            } else {
                playerTurn(p2,p1);
            }
        }

        if(p1.alive()) {
            System.out.println(p1.name+" Wins");
            return true;
        }

        System.out.println(p2.name+" Wins");
        return false;
    }

    static void arcadeMode() {

        Character player = chooseCharacter();

        ArrayList<Character> enemies = new ArrayList<>();

        enemies.add(new Tyron());
        enemies.add(new Lance());
        enemies.add(new Adrian());
        enemies.add(new Clark());
        enemies.add(new Raze());
        enemies.add(new Marie());
        enemies.add(new Alyana());
        enemies.add(new Katarina());

        for(Character e : enemies) {

            if(e.name.equals(player.name)) continue;

            System.out.println("\nNext Opponent: "+e.name);

            boolean win = battle(player,e,true);

            if(!win) {
                System.out.println("Arcade Run Failed");
                return;
            }

            player.hp += 50;
            player.mana += 50;
        }

        System.out.println("Arcade Completed");
    }

    public static void main(String[] args) {

        System.out.println("VANGUARD DUEL");
        System.out.println("1 Player vs Player");
        System.out.println("2 Player vs Computer");
        System.out.println("3 Arcade");

        int mode = sc.nextInt();

        if(mode==1) {

            System.out.println("Player 1");
            Character p1 = chooseCharacter();

            System.out.println("Player 2");
            Character p2 = chooseCharacter();

            battle(p1,p2,false);
        }

        else if(mode==2) {

            Character player = chooseCharacter();

            Character ai;

            int rand = r.nextInt(8)+1;

            if(rand==1) {
                ai = new Tyron();
            } else if(rand==2) {
                ai = new Lance();
            } else if(rand==3) {
                ai = new Adrian();
            } else if(rand==4) {
                ai = new Clark();
            } else if(rand==5) {
                ai = new Raze();
            } else if(rand==6) {
                ai = new Marie();
            } else if(rand==7) {
                ai = new Alyana();
            } else {
                ai = new Katarina();
            }

            battle(player,ai,true);
        }

        else {

            arcadeMode();
        }
    }
}