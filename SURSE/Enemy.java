import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Enemy extends Entity {
    public int baseDamage;
    public ArrayList<Spell> abilities;

    public Enemy(int life, int mana, int basedamage) {
        super(life, mana);
        this.baseDamage = basedamage;
        Random random = new Random();

        this.fire = random.nextBoolean();  // 50% șansă de imunitate
        this.ice = random.nextBoolean();
        this.earth = random.nextBoolean();

        this.baseDamage = 5 + random.nextInt(11); // Damage între 5 și 15

        this.abilities = new ArrayList<>();

        // Generăm între 3 și 6 abilități aleatorii
        for (int i = 0; i < 3 + random.nextInt(4); i++) {
            String[] types = {"Fire", "Ice", "Earth"};
            String type = types[random.nextInt(3)];

            int damage = 10 + random.nextInt(11);  // Damage între 10 și 20
            int manaUsage = 5 + random.nextInt(6);  // Cost mană între 5 și 10

            Spell spell = new Spell(damage, manaUsage, type);
            abilities.add(spell);
        }
    }

    public Spell getRandomAbility() {
        Random random = new Random();
        if (abilities.isEmpty()) {
            return null;
        }

        return abilities.get(random.nextInt(abilities.size()));
    }

    @Override
    public void receiveDamage(int damage) {
        Random random = new Random();
        // 50% șansă să evite damage-ul
        if (random.nextBoolean()) {
            System.out.println("Inamicul a evitat daunele!");
        } else {
            damage = random.nextInt(51);
            if ((fire || ice || earth) && damage > 0) {
                damage = damage / 2;
                System.out.println("Inamicul este imun! Daune reduse.");
            }
            if (damage > 0)
                super.receiveDamage(damage);
        }
    }

    @Override
    public int getDamage() {
        Random random = new Random();
        // 50% șansă de damage dublu
        if (random.nextBoolean()) {
            return baseDamage * 2;
        }
        return baseDamage;
    }

    @Override
    public String toString() {
        return "Inamic [Viață: " + currentLife + ", Mana: " + currentMana + ", Damage: " + baseDamage + ", Foc: " + fire + ", Gheață: " + ice + ", Pământ: " + earth + "]";
    }

    public void fight(GCharacter player) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Luptă cu inamicul: " + this.toString());

        while (this.currentLife > 0 && player.getCurrentLife() > 0) {
            System.out.println("Stare curentă:");
            System.out.println(player.toString());
            System.out.println(this.toString());

            System.out.println("Alegeți acțiunea jucătorului:");
            System.out.println("1 - Atacă inamicul");
            System.out.println("2 - Folosește abilitate");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.println("Jucătorul atacă!");
                int playerDamage = player.getDamage();
                if (random.nextBoolean()) {
                    playerDamage *= 2;
                    System.out.println("Jucătorul dă damage dublu!");
                }
                if (random.nextBoolean()) {
                    System.out.println("Inamicul a evitat damage-ul!");
                } else {
                    this.receiveDamage(playerDamage);
                    System.out.println("Inamicul primește " + playerDamage + " damage!");
                }
            } else {
                System.out.println("Jucătorul folosește o abilitate!");
                Spell chosenAbility = player.chooseAbility();
                int damage = chosenAbility.getDamage();
                int manaUsage = chosenAbility.getManaUsage();

                if (player.getCurrentMana() >= manaUsage) {
                    player.decreaseMana(manaUsage);
                    if (random.nextBoolean()) {
                        damage *= 2;
                        System.out.println("Jucătorul dă damage dublu!");
                    }
                    if (random.nextBoolean()) {
                        System.out.println("Inamicul a evitat damage-ul!");
                    } else {
                        this.receiveDamage(damage);
                        System.out.println("Inamicul primește " + damage + " damage!");
                    }
                } else {
                    System.out.println("Jucătorul nu are suficientă mană pentru a folosi abilitatea!");
                }
            }

            if (player.getCurrentLife() <= 0) {
                System.out.println("Jucătorul a murit! Inamicul a câștigat!");
                break;
            }

            System.out.println("Acțiunea inamicului:");
            if (this.currentMana > 0 && random.nextBoolean()) {
                System.out.println("Inamicul folosește o abilitate!");
                Spell chosenAbility = abilities.get(random.nextInt(abilities.size()));
                int damage = chosenAbility.getDamage();
                int manaUsage = chosenAbility.getManaUsage();

                if (this.currentMana >= manaUsage) {
                    this.currentMana -= manaUsage;
                    if (random.nextBoolean()) {
                        damage *= 2;
                        System.out.println("Inamicul dă damage dublu!");
                    }
                    if (random.nextBoolean()) {
                        System.out.println("Jucătorul a evitat damage-ul!");
                    } else {
                        player.receiveDamage(damage);
                        System.out.println("Jucătorul primește " + damage + " damage!");
                    }
                } else {
                    System.out.println("Inamicul atacă normal!");
                    int enemyDamage = getDamage();
                    if (random.nextBoolean()) {
                        enemyDamage *= 2;
                        System.out.println("Inamicul dă damage dublu!");
                    }
                    if (random.nextBoolean()) {
                        System.out.println("Jucătorul a evitat damage-ul!");
                    } else {
                        player.receiveDamage(enemyDamage);
                        System.out.println("Jucătorul primește " + enemyDamage + " damage!");
                    }
                }
            } else {
                System.out.println("Inamicul atacă normal!");
                int enemyDamage = getDamage();
                if (random.nextBoolean()) {
                    enemyDamage *= 2;
                    System.out.println("Inamicul dă damage dublu!");
                }
                if (random.nextBoolean()) {
                    System.out.println("Jucătorul a evitat damage-ul!");
                } else {
                    player.receiveDamage(enemyDamage);
                    System.out.println("Jucătorul primește " + enemyDamage + " damage!");
                }
            }

            if (this.currentLife <= 0) {
                System.out.println("Inamicul a fost învins! Jucătorul a câștigat!");
                break;
            }
        }
    }
}
