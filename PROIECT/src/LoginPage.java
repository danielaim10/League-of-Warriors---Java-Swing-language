import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

class LoginPage extends JPanel {
    private JComboBox<String> characterType;
    private JButton startButton;
    private JButton quitButton;

    public LoginPage(JFrame frame) {
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Choose Your Character", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        characterType = new JComboBox<>(new String[]{"WARRIOR", "MAGE", "ROGUE"});
        startButton = new JButton("Start Game");
        quitButton = new JButton("Quit");

        startButton.addActionListener((ActionEvent e) -> {
            String selectedCharacter = (String) characterType.getSelectedItem();
            GCharacter player = CharacterFactory.createCharacter(selectedCharacter, "Hero");
            frame.getContentPane().removeAll();
            frame.add(new GamePage(frame, player));
            frame.revalidate();
            frame.repaint();
        });
        quitButton.addActionListener((ActionEvent e) -> {
            System.exit(0);
        });

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 1, 5, 5));
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);

        add(title, BorderLayout.NORTH);
        add(characterType, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
