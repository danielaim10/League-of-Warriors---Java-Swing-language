import javax.swing.*;
import java.awt.*;

class AbilityPage extends JPanel {
    private JFrame battleFrame;
    private GCharacter player;
    private Enemy enemy;
    private GamePage gamePage;
    private AbilityPage abilityPage;

    public AbilityPage(JFrame battleFrame, GCharacter player, Enemy enemy, GamePage gamePage) {
        this.battleFrame = battleFrame;
        this.player = player;
        this.enemy = enemy;
        this.gamePage =gamePage;

        if (!player.abilities.isEmpty()) {
            System.out.println("Alege abilitatea pe care să o folosești:");
            for (int i = 0; i < player.abilities.size(); i++) {
                Spell spell = player.abilities.get(i);
            }}

            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setBorder(BorderFactory.createTitledBorder("Alege abilitatea"));
            // Afișează abilitățile disponibile sub formă de butoane
            JLabel abilitiesLabel = new JLabel("Alege o abilitate:");
            abilitiesLabel.setFont(new Font("Arial", Font.PLAIN, 16));
            abilitiesLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            add(abilitiesLabel);

            for (Spell spell : player.abilities) {
                JButton abilityButton = new JButton(spell.toString());
                abilityButton.setFont(new Font("Arial", Font.BOLD, 14));
                abilityButton.setAlignmentX(Component.CENTER_ALIGNMENT);

                abilityButton.addActionListener(e -> useAbility(spell));
                add(Box.createVerticalStrut(10));
                add(abilityButton);
            }
        }


    private void useAbility(Spell spell) {
        if (player.getCurrentMana() >= spell.getManaUsage()) {

            player.decreaseMana(spell.getManaUsage());
            enemy.receiveDamage(spell.getDamage());
            player.abilities.remove(spell);

            JOptionPane.showMessageDialog(this, "Ai folosit abilitatea: " + spell);

            gamePage.updateBattleState(enemy);
            gamePage.openBattlePage(enemy);

            Window window = SwingUtilities.getWindowAncestor(this);
            if (window != null) {
                window.dispose();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Nu ai suficienta mana pentru aceasta abilitate");
        }
    }
}
