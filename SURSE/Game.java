import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Game {
    private static Game instance;

    private Game() {
    }
    public static Game getInstance() {
        if (instance == null) {
            instance = new Game();
        }
        return instance;
    }
    public void run() {
        Random random = new Random();
        int lines = 3 + random.nextInt(7);
        int columns = 3 + random.nextInt(7);
        Grid grid = Grid.generateMap(lines, columns);

        Scanner scanner = new Scanner(System.in);
        boolean gameRunning = true;

        System.out.println("Alege un tip de caracter:");
        System.out.println("1 - WARRIOR");
        System.out.println("2 - MAGE");
        System.out.println("3 - ROUGE");
        String charChoice = scanner.nextLine();
        String charType = "";

        if (charChoice.equals("1")) {
            charType = "WARRIOR";
        } else if (charChoice.equals("2")) {
            charType = "MAGE";
        } else if (charChoice.equals("3")) {
            charType = "ROUGE";
        } else {
            System.out.println("Opțiune invalidă.");
        }
        grid.player = CharacterFactory.createCharacter(charType, "Hero");
        while (gameRunning) {
            for (ArrayList<Cell> row : grid) {
                for (Cell cell : row) {
                    if (cell.isVisited() && cell.getType() != CellEntityType.PLAYER)
                        System.out.print(" V ");
                    else {
                        switch (cell.getType()) {
                            case PLAYER -> System.out.print(" P ");  // Player
                            case VOID -> System.out.print(" N ");    // Nevizitat
                            case SANCTUARY -> System.out.print(" S "); // Sanctuary
                            case ENEMY -> System.out.print(" E ");   // Enemy
                            case PORTAL -> System.out.print(" F ");  // Portal
                        }
                    }
                }
                System.out.println();
            }

            System.out.println("Introduceți o comandă (N/S/E/W pentru Nord/Sud/Est/Vest sau Q pentru a ieși):");
            String command = scanner.nextLine().toUpperCase();

                switch (command) {
                    case "N" -> grid.goNorth();
                    case "S" -> grid.goSouth();
                    case "E" -> grid.goEast();
                    case "W" -> grid.goWest();
                    case "Q" -> {
                        System.out.println("Joc încheiat. La revedere!");
                        gameRunning = false;
                    }
                    default -> System.out.println("Comandă invalidă. Încercați din nou.");
                }

                CellEntityType currentCell = grid.currentCell;
                switch (currentCell) {
                    case ENEMY -> {
                        grid.player.generateAbilities();
                        System.out.println("Inamic întâlnit! Pregătește-te de luptă!");
                        Enemy enemy = new Enemy(50 + random.nextInt(51), 50 + random.nextInt(21), 15 + random.nextInt(11));
                        boolean battleRunning = true;
                        while (battleRunning && enemy.getCurrentLife() > 0 && grid.player.getCurrentLife() > 0) {
                            System.out.println("Alege opțiunea ta:");
                            System.out.println("1 - Atac normal");
                            System.out.println("2 - Folosește o abilitate");
                            int choice = 0;
                            while (true) {
                                try {
                                    choice = Integer.parseInt(scanner.nextLine());
                                    if (choice < 1 || choice > 2) {
                                        System.out.println("Opțiune invalidă. Încercați din nou.");
                                        continue;
                                    }
                                    break;
                                } catch (NumberFormatException e) {
                                    System.out.println("Te rugăm să introduci un număr valid.");
                                }
                            }
                            if (choice == 1) {
                                // Atac normal
                                int damage = grid.player.getDamage();
                                enemy.receiveDamage(damage);
                                System.out.println("Ai atacat inamicul cu un atac normal! Damage: " + damage);
                            } else if (choice == 2) {

                                if (!grid.player.abilities.isEmpty()) {
                                    System.out.println("Alege abilitatea pe care să o folosești:");
                                    for (int i = 0; i < grid.player.abilities.size(); i++) {
                                        Spell spell = grid.player.abilities.get(i);
                                        System.out.println((i + 1) + " - " + spell.toString());
                                    }

                                    int abilityChoice = 0;
                                    while (true) {
                                        try {
                                            abilityChoice = Integer.parseInt(scanner.nextLine());
                                            if (abilityChoice <= 0 || abilityChoice > grid.player.abilities.size()) {
                                                System.out.println("Abilitate invalidă. Încercați din nou.");
                                                continue;
                                            }
                                            break;
                                        } catch (NumberFormatException e) {
                                            System.out.println("Te rugăm să introduci un număr valid.");
                                        }
                                    }

                                    Spell chosenSpell = grid.player.abilities.get(abilityChoice - 1);
                                    if (grid.player.getCurrentMana() >= chosenSpell.getManaUsage()) {
                                        grid.player.useAbility(chosenSpell, enemy);
                                        grid.player.abilities.remove(abilityChoice - 1);
                                    } else {
                                        System.out.println("Nu ai suficientă mană pentru această abilitate!");
                                    }
                                } else {
                                    System.out.println("Nu ai nicio abilitate disponibilă!");
                                }
                            }

                            System.out.println("Viața inamicului: " + enemy.getCurrentLife() + " | Mana inamicului: " + enemy.getCurrentMana());
                            System.out.println("Viața jucătorului: " + grid.player.getCurrentLife() + " | Mana jucătorului: " + grid.player.getCurrentMana());

                            if (enemy.getCurrentLife() <= 0) {
                                System.out.println("Ai învins inamicul!");
                                grid.player.regenerateLife(grid.player.getMaxLife() * 2); // Viața se dublează
                                grid.player.regenerateMana(grid.player.getMaxMana()); // Mana se regenerează complet
                                grid.player.gainExperience(random.nextInt(51) + 50); // Primește între 50 și 100 puncte de experiență
                                break;
                            }

                            System.out.println("Inamicul ripostează!");
                            if (enemy.getCurrentMana() > 0 && choice == 2) {

                                Spell enemySpell = enemy.getRandomAbility();
                                if (enemy.getCurrentMana() >= enemySpell.getManaUsage()) {
                                    enemy.useAbility(enemySpell, grid.player);
                                    System.out.println("Inamicul a folosit abilitatea: " + enemySpell.getElement());
                                } else {
                                    System.out.println("Inamicul nu are suficientă mană pentru a folosi o abilitate!");
                                }
                            } else {

                                int enemyDamage = enemy.getDamage();
                                grid.player.receiveDamage(enemyDamage);
                                System.out.println("Inamicul te-a atacat normal! Damage: " + enemyDamage);
                            }

                            System.out.println("Viața inamicului: " + enemy.getCurrentLife() + " | Mana inamicului: " + enemy.getCurrentMana());
                            System.out.println("Viața jucătorului: " + grid.player.getCurrentLife() + " | Mana jucătorului: " + grid.player.getCurrentMana());

                            if (grid.player.getCurrentLife() <= 0) {
                                System.out.println("GAME OVER");
                                gameRunning = false;
                                break;
                            }
                        }
                    }
                    case SANCTUARY -> {
                        System.out.println("Sanctuar găsit! Îți regenezi viața și mana.");

                        int lifeRegenerated = random.nextInt(grid.player.getMaxLife() / 2) + grid.player.getMaxLife() / 5;
                        int manaRegenerated = random.nextInt(grid.player.getMaxMana() / 2) + grid.player.getMaxMana() / 5;

                        grid.player.regenerateLife(grid.player.getCurrentLife() + lifeRegenerated);
                        grid.player.regenerateMana(grid.player.getCurrentMana() + manaRegenerated);

                        System.out.println("Viață regenerată: " + lifeRegenerated);
                        System.out.println("Mana regenerată: " + manaRegenerated);
                    }
                    case PORTAL -> {
                        System.out.println("Portal găsit! Ai trecut la nivelul următor!");

                        int experienceGained = grid.player.currentLevel * 5;
                        grid.player.gainExperience(experienceGained);
                        System.out.println("Ai câștigat " + experienceGained + " puncte de experiență!");

                        // Incrementăm nivelul și reinitializăm viața și mana
                        grid.player.currentLevel++;
                        grid.player.regenerateLife(grid.player.getMaxLife());
                        grid.player.regenerateMana(grid.player.getMaxMana());
                        System.out.println("Viața și mana au fost restaurate complet!");

                        // Generăm o nouă hartă
                        lines = 3 + random.nextInt(7);
                        columns = 3 + random.nextInt(7);
                        grid = Grid.generateMap(lines, columns);

                        System.out.println("O nouă hartă a fost generată! Continuă aventura!");
                    }
                    default -> System.out.println("Te afli într-o zonă goală.");
                }

            System.out.println();
        }
        scanner.close();
    }

public void test() {
    // Configurare hartă
    int k = 1;
    Scanner scanner = new Scanner(System.in);
    boolean gameRunning = true;
    Grid grid = new Grid(5, 5); // Hartă de 5x5
    for (int i = 0; i < 5; i++) {
        ArrayList<Cell> row = new ArrayList<>();
        for (int j = 0; j < 5; j++) {
            row.add(new Cell(i, j, CellEntityType.VOID));
        }
        grid.add(row);
    }
    for (int i = 0; i < 5; i++) {
        for (int j = 0; j < 5; j++) {
            grid.get(i).get(j).setType(CellEntityType.VOID);
        }
    }
    grid.get(0).get(3).setType(CellEntityType.SANCTUARY);
    grid.get(1).get(3).setType(CellEntityType.SANCTUARY);
    grid.get(2).get(0).setType(CellEntityType.SANCTUARY);
    grid.get(4).get(3).setType(CellEntityType.SANCTUARY);
    grid.get(3).get(4).setType(CellEntityType.ENEMY);
    grid.get(4).get(4).setType(CellEntityType.PORTAL);
    grid.get(0).get(0).setType(CellEntityType.PLAYER);
    grid.playerCell = grid.get(0).get(0);

    System.out.println("Alege un tip de caracter:");
    System.out.println("1 - WARRIOR");
    System.out.println("2 - MAGE");
    System.out.println("3 - ROUGE");
    String charChoice = scanner.nextLine();
    String charType = "";

    if (charChoice.equals("1")) {
        charType = "WARRIOR";
    } else if (charChoice.equals("2")) {
        charType = "MAGE";
    } else if (charChoice.equals("3")) {
        charType = "ROUGE";
    } else {
        System.out.println("Opțiune invalidă.");
    }
    grid.player = CharacterFactory.createCharacter(charType, "Hero");
    while (gameRunning) {
        for (ArrayList<Cell> row : grid) {
            for (Cell cell : row) {
                if (cell.isVisited() && cell.getType() != CellEntityType.PLAYER)
                    System.out.print(" V ");
                else {
                    switch (cell.getType()) {
                        case PLAYER -> System.out.print(" P ");  // Player
                        case VOID -> System.out.print(" N ");    // Nevizitat
                        case SANCTUARY -> System.out.print(" S "); // Sanctuary
                        case ENEMY -> System.out.print(" E ");   // Enemy
                        case PORTAL -> System.out.print(" F ");  // Portal
                    }
                }
            }
            System.out.println();
        }
        if(k == 2){
            gameRunning = false;
            continue;
        }
        k++;
        // Pasul 3: Deplasare 3 celule la dreapta
        System.out.println("Pasul 3: Deplasare 3 celule la dreapta");
        grid.goEast();
        grid.goEast();
        grid.goEast();

        // Pasul 4: Regenerare viață și mana
        System.out.println("Pasul 4: Regenerare viață și mana în sanctuar");
        grid.currentCell = CellEntityType.SANCTUARY;
        grid.player.regenerateLife(grid.player.getMaxLife());
        grid.player.regenerateMana(grid.player.getMaxMana());

        // Pasul 5: Deplasare 1 celulă la dreapta și 3 în jos
        System.out.println("Pasul 5: Deplasare 1 celulă la dreapta și 3 în jos");
        grid.goEast();
        grid.goSouth();
        grid.goSouth();
        grid.goSouth();
        // Pasul 6: Luptă cu inamicul
        System.out.println("Pasul 6: Luptă cu inamicul");
        grid.currentCell = CellEntityType.ENEMY;
        Enemy enemy = new Enemy(100, 50, 20);
        while (enemy.getCurrentLife() > 0 && grid.player.getCurrentLife() > 0) {
            // Atac normal
            int damage = grid.player.getDamage();
            enemy.receiveDamage(damage);
            System.out.println("Atac normal: " + damage);
            if (enemy.getCurrentLife() <= 0) break;

            // Riposta inamicului
            int enemyDamage = enemy.getDamage();
            grid.player.receiveDamage(enemyDamage);
            System.out.println("Riposta inamicului: " + enemyDamage);
        }

        if (grid.player.getCurrentLife() > 0) {
            System.out.println("Inamicul a fost învins!");
        } else {
            System.out.println("Jucătorul a fost învins!");
        }

        // Pasul 7: Deplasare pe celula de final
        System.out.println("Pasul 7: Deplasare pe celula de final");
        grid.goWest();
        grid.goSouth();
        System.out.println("Ai ajuns la portal! Test complet.");
    }
}
}
