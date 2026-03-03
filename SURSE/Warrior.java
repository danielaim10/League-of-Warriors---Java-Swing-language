import java.util.Random;

public class Warrior extends GCharacter {
    public Warrior(String name) {
        super(name, 100,100,20, 10, 15); // Exemplu de valori inițiale: strength, charisma, dexterity.
        this.fire = true;
    }

    @Override
    public void adjustAttributes() {
        this.strength += this.level * 2;
    }

    @Override
    public int getPrimaryAttribute() {
        return this.strength;
    }
    @Override
    public void receiveDamage(int damage) {
        Random random  = new Random();
        if (random.nextDouble() < (this.strength * 0.015)) {
            damage /= 2;
            System.out.println(name + " a evitat parțial atacul! Damage redus la: " + damage);
        }
        super.receiveDamage(damage);
    }

    @Override
    public int getDamage() {
        Random random = new Random();
        int baseDamage = 10 + (this.charisma / 3);
        if (random.nextDouble() < (this.dexterity * 0.005)) {
            baseDamage *= 2;
            System.out.println(name + " a lovit cu un atac magic puternic! Damage: " + baseDamage);
        }
        return baseDamage;
    }
}

