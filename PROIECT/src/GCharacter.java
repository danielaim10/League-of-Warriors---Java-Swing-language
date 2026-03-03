import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public abstract class GCharacter extends Entity {
    public String name;
    public int experience;
    public int currentLevel;
    public int strength;
    public int charisma;
    public int dexterity;
    public boolean isFirstFight;
    public ArrayList<Spell> abilities;
    public int enemiesdefeated;

    public GCharacter(String name, int life, int mana, int strength, int charisma, int dexterity) {
        super(life, mana, false, false, false);
        this.name = name;
        this.strength = strength;
        this.charisma = charisma;
        this.dexterity = dexterity;
        this.abilities = new ArrayList<>();
        this.currentLife = 100;
        this.maxLife = 100;
        this.currentMana = 100;
        this.maxMana = 100;
        this.experience = 0;
        this.currentLevel = 1;
        this.enemiesdefeated =0;

    }

    public String getName(){
        return name;
    }
    public int getCurrentLevel(){
        return currentLevel;
    }
    public int getExperience(){
        return experience;
    }
    public int getCurrentLife(){
        return currentLife;
    }
    public int getCurrentMana(){
        return currentMana;
    }
    public int getEnemiesdefeated(){
        return enemiesdefeated;
    }

    public void increaselevel(){
        this.currentLevel = this.currentLevel + 1;
    }
    public void incEnemiesDefeated(){
        this.enemiesdefeated =this.enemiesdefeated + 1;
    }

    public abstract void adjustAttributes();

    @Override
    public void receiveDamage(int damage) {
        Random random = new Random();
        if (random.nextInt(2) == 1) {
            damage /= 2;
        }
        currentLife -= damage;
        if (currentLife < 0) currentLife = 0;
    }

    @Override
    public int getDamage() {
        int baseDamage = 10;
        Random random = new Random();
        if (random.nextInt(2) == 1) {
            baseDamage *= 2;
        }
        return baseDamage + getPrimaryAttribute() / 2;
    }

    public void gainExperience(int amount) {
        this.experience += amount;

        /*int requiredExperience = currentLevel * 100;

        while (experience >= requiredExperience) {
            experience -= requiredExperience;
            currentLevel++;
            System.out.println("Felicitări! Ai avansat la nivelul " + currentLevel + "!");
            adjustAttributes();
            //requiredExperience = currentLevel * 100;
        }*/
        //int experienceToNextLevel = requiredExperience - experience;
        //System.out.println("Îți mai trebuie " + experienceToNextLevel + " puncte de experiență pentru nivelul următor.");
    }


    public abstract int getPrimaryAttribute();

    public void generateAbilities() {
        Random random = new Random();
        String[] elements = {"fire", "ice", "earth"};
        for (int i = 0; i < 3 + random.nextInt(4); i++) {
            String element = elements[random.nextInt(3)];
            int damage = random.nextInt(20) + 10; // Daune între 10 și 30
            int manaUsage = random.nextInt(10) + 5; // Mana utilizată între 5 și 15
            abilities.add(new Spell(manaUsage, damage, element));
        }
    }

    public Spell chooseAbility() {
        if (abilities.isEmpty()) {
            System.out.println("Nu ai abilități disponibile!");
            return null;
        }

        System.out.println("Alege o abilitate:");
        for (int i = 0; i < abilities.size(); i++) {
            Spell spell = abilities.get(i);
            System.out.println((i + 1) + " - " + spell.getElement() + " (Damage: " + spell.getDamage() + ", Mana: " + spell.getManaUsage() + ")");
        }

        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.print("Introdu numărul abilității dorite: ");
            try {
                choice = Integer.parseInt(scanner.nextLine()) - 1;
                if (choice >= 0 && choice < abilities.size()) {
                    return abilities.get(choice);
                }
                System.out.println("Număr invalid. Încearcă din nou.");
            } catch (NumberFormatException e) {
                System.out.println("Input invalid. Introdu un număr valid.");
            }
        }
    }

    public void decreaseMana(int amount) {
        if (amount > currentMana) {
            System.out.println("Nu ai suficientă mană pentru a efectua această acțiune!");
        } else {
            currentMana -= amount;
            System.out.println("Mana a fost redusă cu " + amount + ". Mana curentă: " + currentMana);
        }
    }
}