import javax.swing.*;
import java.awt.*;
import java.util.Random;

class GamePage extends JPanel {
    private static GamePage instance;
    private JLabel infoPanel;
    private JPanel gridPanel;
    private JButton[][] gridButtons;
    private JPanel movesPanel;
    private Grid grid;
    private boolean gameRunning = true;
    private JPanel sidebar;

    public GamePage(JFrame frame, GCharacter player) {
        setLayout(new BorderLayout());
        grid = new Grid(0,0);
        setGrid();
        grid = Grid.generateMap(grid.lines, grid.columns);
        grid.player = player;

        infoPanel = new JLabel("Character: " + player.getName(), SwingConstants.CENTER);
        infoPanel.setFont(new Font("Arial", Font.BOLD, 16));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        setTable();
        updateGrid();
        this.sidebar = new JPanel(new BorderLayout());
        setPanel(sidebar);

        JButton backButton = new JButton("Back to Start");
        backButton.setFont(new Font("Arial", Font.BOLD, 12));
        backButton.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new LoginPage(frame));
            frame.revalidate();
            frame.repaint();
        });
        sidebar.add(backButton, BorderLayout.SOUTH);

        movesPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        movesPanel.setBorder(BorderFactory.createTitledBorder("Moves"));

        JButton northButton = new JButton("NORTH");
        northButton.setFont(new Font("Arial", Font.BOLD, 12));
        northButton.addActionListener(e -> executeMove(() -> grid.goNorth()));
        movesPanel.add(northButton);

        JButton southButton = new JButton("SOUTH");
        southButton.setFont(new Font("Arial", Font.BOLD, 12));
        southButton.addActionListener(e -> executeMove(() -> grid.goSouth()));
        movesPanel.add(southButton);

        JButton eastButton = new JButton("EAST");
        eastButton.setFont(new Font("Arial", Font.BOLD, 12));
        eastButton.addActionListener(e -> executeMove(() -> grid.goEast()));
        movesPanel.add(eastButton);

        JButton westButton = new JButton("WEST");
        westButton.setFont(new Font("Arial", Font.BOLD, 12));
        westButton.addActionListener(e -> executeMove(() -> grid.goWest()));
        movesPanel.add(westButton);

        sidebar.add(movesPanel, BorderLayout.NORTH);

        add(infoPanel, BorderLayout.NORTH);
        add(gridPanel, BorderLayout.CENTER);
        add(sidebar, BorderLayout.EAST);
    }

    public static synchronized GamePage getInstance(JFrame frame, GCharacter player) {
        if (instance == null) {
            instance = new GamePage(frame, player);
        }
        return instance;
    }

    private void updateGrid() {
        for (int i = 0; i < grid.lines; i++) {
            for (int j = 0; j < grid.columns; j++) {
                Cell cell = grid.get(i).get(j);
                String text = switch (cell.getType()) {
                    case PLAYER -> "P";
                    case VOID -> cell.isVisited() ? "V" : "?";
                    case SANCTUARY -> "?";
                    case ENEMY -> "?";
                    case PORTAL -> "?";
                };
                gridButtons[i][j].setText(text);
            }
        }
    }
    private void setGrid(){
        Random random = new Random();
        grid.lines = 3 + random.nextInt(7);
        grid.columns = 3 + random.nextInt(7);
    }
    private void setTable(){
        gridPanel = new JPanel(new GridLayout(grid.lines, grid.columns));
        gridButtons = new JButton[grid.lines][grid.columns];
        for (int i = 0; i < grid.lines; i++) {
            for (int j = 0; j < grid.columns; j++) {
                JButton cell = new JButton("?");
                cell.setFont(new Font("Arial", Font.BOLD, 20));
                gridButtons[i][j] = cell;
                gridPanel.add(cell);
            }
        }
    }
    private void executeMove(MoveAction action) {
        if (gameRunning) {
            try {
                action.execute();
                updateGrid();
                checkCellEvent();
            } catch (InvalidCommandException ex) {
                JOptionPane.showMessageDialog(this, "Invalid move: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    interface MoveAction {
        void execute() throws InvalidCommandException;
    }

    private void setPanel(JPanel sidebar) {
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            JPanel statsPanel = new JPanel(new GridLayout(4, 2, 5, 5));
            statsPanel.setBorder(BorderFactory.createTitledBorder("Stats"));

            statsPanel.add(new JLabel("Level:"));
            JTextField levelField = new JTextField(String.valueOf(grid.player.getCurrentLevel()));
            levelField.setEditable(false);
            statsPanel.add(levelField);

            statsPanel.add(new JLabel("Experience:"));
            JTextField expField = new JTextField(String.valueOf(grid.player.getExperience()));
            expField.setEditable(false);
            statsPanel.add(expField);

            statsPanel.add(new JLabel("Health:"));
            JTextField healthField = new JTextField(String.valueOf(grid.player.getCurrentLife()));
            healthField.setEditable(false);
            statsPanel.add(healthField);

            statsPanel.add(new JLabel("Mana:"));
            JTextField manaField = new JTextField(String.valueOf(grid.player.getCurrentMana()));
            manaField.setEditable(false);
            statsPanel.add(manaField);

            sidebar.add(statsPanel, BorderLayout.CENTER);
        }

    private void checkCellEvent() {

        Random random = new Random();
        CellEntityType currentCell = grid.currentCell;
        switch (currentCell) {
            case SANCTUARY:
                JOptionPane.showMessageDialog(this, "Sanctuar găsit!");

                int lifeRegenerated = random.nextInt(grid.player.getMaxLife() / 2) + grid.player.getMaxLife() / 5;
                int manaRegenerated = random.nextInt(grid.player.getMaxMana() / 2) + grid.player.getMaxMana() / 5;

                grid.player.regenerateLife(grid.player.getCurrentLife() + lifeRegenerated);
                grid.player.regenerateMana(grid.player.getCurrentMana() + manaRegenerated);
                setPanel(sidebar);
                break;
            case ENEMY:
                JOptionPane.showMessageDialog(this, "Inamic întâlnit! Pregătește-te de luptă.");
                grid.player.generateAbilities();
                Enemy enemy = new Enemy(50 + random.nextInt(51), 50 + random.nextInt(21), 15 + random.nextInt(11));
                openBattlePage(enemy);
                break;
            case PORTAL:
                JOptionPane.showMessageDialog(this, "Portal găsit! Ai trecut la nivelul următor!");
                GCharacter currentPlayer = grid.player;

                int experienceGained = grid.player.currentLevel * 5;
                grid.player.gainExperience(experienceGained);
                JOptionPane.showMessageDialog(this, "Ai câștigat " + experienceGained + " puncte de experiență!");


                grid.player.increaselevel();
                grid.player.regenerateLife(grid.player.getMaxLife());
                grid.player.regenerateMana(grid.player.getMaxMana());

                setGrid();
                grid = Grid.generateMap(grid.lines, grid.columns);
                grid.player = currentPlayer;

                JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
                if (frame != null) {
                    frame.getContentPane().removeAll();
                    frame.add(new EndPage(frame, grid));
                    frame.revalidate();
                    frame.repaint();
                }
                break;

            case VOID:
                JOptionPane.showMessageDialog(this, "Pustiu. Continua jocul.");
                break;
        }
    }


    public void openBattlePage(Enemy enemy) {

        JFrame battleFrame = new JFrame("Battle");
        battleFrame.setSize(400, 400);

        battleFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel battlePanel = new JPanel();
        battlePanel.setLayout(new GridLayout(6, 2));

        JLabel enemyLabel = new JLabel("Inamic");
        JLabel playerLabel = new JLabel("Jucător");

        JLabel enemyHealthLabel = new JLabel("Sănătate: " + enemy.getCurrentLife());
        JLabel enemyManaLabel = new JLabel("Mana: " + enemy.getCurrentMana());
        JLabel playerHealthLabel = new JLabel("Sănătate: " + grid.player.getCurrentLife());
        JLabel playerManaLabel = new JLabel("Mana: " + grid.player.getCurrentMana());

        battlePanel.add(enemyLabel);
        battlePanel.add(playerLabel);
        battlePanel.add(enemyHealthLabel);
        battlePanel.add(playerHealthLabel);
        battlePanel.add(enemyManaLabel);
        battlePanel.add(playerManaLabel);

        JButton attackButton = new JButton("Atack");
        attackButton.setFont(new Font("Arial", Font.BOLD, 12));
        attackButton.addActionListener(e -> {

            int damage = grid.player.getDamage();
            enemy.receiveDamage(damage);
            JOptionPane.showMessageDialog(battleFrame, "Atack! Damage: " + damage);
            if (enemy.getCurrentLife() > 0) {

                performEnemyAttack(enemy);
            }

            enemyHealthLabel.setText("Health: " + enemy.getCurrentLife());
            updateBattleState(enemy);
        });

        JButton abilityButton = new JButton("Use ability");
        abilityButton.setFont(new Font("Arial", Font.BOLD, 12));
        abilityButton.addActionListener(e -> {
            battleFrame.getContentPane().removeAll();
            battleFrame.add(new AbilityPage(battleFrame, grid.player, enemy, this));
            battleFrame.revalidate();
            battleFrame.repaint();

        });
        if (grid.player.abilities.isEmpty())
            JOptionPane.showMessageDialog(this, "Nu ai nicio abilitate disponibila");

            battlePanel.add(attackButton);
            battlePanel.add(abilityButton);

            battleFrame.add(battlePanel);
            battleFrame.setVisible(true);

    }

    public void updateBattleState(Enemy enemy) {
        if (enemy.getCurrentLife() <= 0) {
            JOptionPane.showMessageDialog(this, "Ai învins inamicul!", "Victorie", JOptionPane.INFORMATION_MESSAGE);
            grid.player.incEnemiesDefeated();
            updateGrid();
            setPanel(sidebar);
        } else if (grid.player.getCurrentLife() <= 0) {

            JOptionPane.showMessageDialog(this, "Ai pierdut lupta! Joc terminat.", "Game Over", JOptionPane.ERROR_MESSAGE);

            JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
            if (frame != null) {
                frame.getContentPane().removeAll();
                frame.add(new EndPage(frame, grid));
                frame.revalidate();
                frame.repaint();
            }
        }

        revalidate();
        repaint();
    }
    private void performEnemyAttack(Enemy enemy) {
        Random random = new Random();
        int choice =random.nextInt(2);
        if (enemy.getCurrentMana() > 0 && !enemy.abilities.isEmpty() && choice == 1) {

            Spell enemySpell = enemy.getRandomAbility();
            if (enemy.getCurrentMana() >= enemySpell.getManaUsage()) {
                enemy.useAbility(enemySpell, grid.player);
                JOptionPane.showMessageDialog(this, "Inamicul a folosit abilitatea: " + enemySpell.getElement());

            }
        } else {

            int damage = enemy.getDamage();
            grid.player.receiveDamage(damage);
            JOptionPane.showMessageDialog(this, "Inamicul te-a atacat! Damage: " + damage);
        }

        updateBattleState(enemy);
    }

}
