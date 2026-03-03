import java.util.Random;

public class Mage extends GCharacter {
    public Mage(String name) {
        super(name,100,100, 10, 20, 15);
        this.ice = true;
    }

    @Override
    public void adjustAttributes() {
        this.charisma += this.level * 2;
    }

    @Override
    public int getPrimaryAttribute() {
        return this.charisma;
    }
    @Override
    public void receiveDamage(int damage) {
        Random random  = new Random();
        if (random.nextDouble() < (this.charisma * 0.015)) {
            damage /= 2;
            System.out.println(name + " a evitat parțial atacul! Damage redus la: " + damage);
        }
        super.receiveDamage(damage);
    }

    @Override
    public int getDamage() {
        Random random = new Random();
        int baseDamage = 10 + (this.strength / 3);
        if (random.nextDouble() < (this.dexterity * 0.005)) {
            baseDamage *= 2;
            System.out.println(name + " a lovit cu un atac magic puternic! Damage: " + baseDamage);
        }
        return baseDamage;
    }
}
