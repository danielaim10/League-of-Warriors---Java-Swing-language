import java.util.Random;

public class Rogue extends GCharacter {
    public Rogue(String name) {
        super(name,100,100, 15, 10, 20);
        this.earth = true;
    }

    @Override
    public void adjustAttributes() {
        this.dexterity += this.level * 2;
    }

    @Override
    public int getPrimaryAttribute() {
        return this.dexterity;
    }
    @Override
    public void receiveDamage(int damage) {
        Random random  = new Random();
        if (random.nextDouble() < (this.dexterity * 0.015)) {
            damage /= 2;
            System.out.println(name + " a evitat parțial atacul! Damage redus la: " + damage);
        }
        super.receiveDamage(damage);
    }

    @Override
    public int getDamage() {
        Random random = new Random();
        int baseDamage = 10 + (this.charisma / 3);
        if (random.nextDouble() < (this.strength * 0.005)) {
            baseDamage *= 2;
            System.out.println(name + " a lovit cu un atac magic puternic! Damage: " + baseDamage);
        }
        return baseDamage;
    }
}

