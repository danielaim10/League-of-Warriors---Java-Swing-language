import java.util.ArrayList;
import java.util.Random;

interface Battle{
    void receiveDamage(int damage);
    int getDamage();
}

public abstract class Entity implements Battle, Element<Entity> {
    public ArrayList<Spell> abilities;
    public int currentLife;
    public int maxLife;
    public int currentMana;
    public int maxMana;
    public boolean ice;
    public boolean fire;
    public boolean earth;
    public int level;

    public Entity(int life, int mana){
        this.currentMana = mana;
        this.currentLife = life;
    }
    public Entity(boolean ice, boolean fire, boolean earth){
        this.ice = ice;
        this.earth = earth;
        this.fire = fire;
    }
    public Entity(int maxLife, int maxMana, boolean ice, boolean fire, boolean earth) {
        this.maxLife = maxLife;
        this.maxMana = maxMana;
        this.ice = ice;
        this.fire = fire;
        this.earth = earth;
        this.currentLife = maxLife;
        this.currentMana = maxMana;
        this.abilities = new ArrayList<>();
        this.level = 1;
    }

    public void accept(Visitor<Entity> visitor) {
        visitor.visit(this);
    }

    public int getCurrentLife(){
        return currentLife;
    }
    public int getMaxLife(){
        return maxLife;
    }
    public int getMaxMana(){
        return maxMana;
    }
    public int getCurrentMana(){
        return currentMana;
    }

    public void regenerateLife(int life){
        if (life > this.maxLife)
            this.currentLife = this.maxLife;
        else
            this.currentLife = life;
    }

    public void regenerateMana(int mana){
        if (mana > this.maxMana)
            this.currentMana = this.maxMana;
        else
            this.currentMana = mana;
    }

    public void generateAbilities() {
        Random random = new Random();
        String[] elements = {"Fire", "Ice", "Earth"};
        int numAbilities = random.nextInt(4) + 3; // Între 3 și 6 abilități
        for (int i = 0; i < numAbilities; i++) {
            String element = elements[random.nextInt(elements.length)];
            int damage = random.nextInt(10) + 5;  // Damage între 5 și 15
            int manaUsage = random.nextInt(5) + 5; // Mana între 5 și 10

            Spell spell = new Spell(damage, manaUsage, element);
            abilities.add(spell);
        }
    }

    public void useAbility(Spell ability, Entity enemy) {
        if (currentMana < ability.getManaUsage()) {
            System.out.println("Nu ai suficientă mană pentru a folosi această abilitate!");
            attackDefault(enemy);
        } else {
            if ((ability.getElement().equals("Fire") && enemy.fire) ||
                    (ability.getElement().equals("Ice") && enemy.ice) ||
                    (ability.getElement().equals("Earth") && enemy.earth)) {
                System.out.println("Inamicul este imun la " + ability.getElement() + "!");
                attackDefault(enemy);
            } else {

                System.out.println("Ai folosit abilitatea: " + ability);
                enemy.receiveDamage(ability.getDamage());
                currentMana -= ability.getManaUsage();
                //abilities.remove(ability);
            }
        }
    }

    public void attackDefault(Entity enemy) {
        int damage = 5;
        System.out.println("Nu ai suficientă mană, folosești un atac normal.");
        enemy.receiveDamage(damage);
    }

    public void displayAbilities() {
        for (Spell spell : abilities) {
            System.out.println(spell);
        }
    }

    @Override
    public void receiveDamage(int damage) {
        if(currentLife < damage)
            currentLife = 0;
        else
        currentLife = currentLife - damage;
    }

    @Override
    public abstract int getDamage();

}



