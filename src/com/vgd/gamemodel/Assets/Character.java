package characterStats;
public abstract class Character {
    public String name;
    public int hp;
    public int mana;
    public int manaPerTurn;

    public Character(String name, int manaPerTurn) {
        this.name = name;
        this.manaPerTurn = manaPerTurn;
        this.hp = baseHp();
        this.mana = baseMana();
    }

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public int getMana() {
        return mana;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public abstract int baseHp();
    public abstract int baseMana();

    public abstract void skill1(Character enemy);
    public abstract void skill2(Character enemy);
    public abstract void skill3(Character enemy);

    public boolean alive() {
        return hp > 0;
    }

    public void gainMana() {
        mana += manaPerTurn;
    }
}