import javax.swing.*;
import java.awt.*;

public class EndPage extends JPanel {
    public EndPage(JFrame frame, Grid grid) {
        setLayout(new BorderLayout());

        JLabel stats = new JLabel("<html>" + grid.getFinalStats(grid) + "</html>", SwingConstants.CENTER);
        stats.setFont(new Font("Arial", Font.BOLD, 18));

        JButton restartButton = new JButton("Joacă din nou");
        restartButton.addActionListener(e -> {
            frame.getContentPane().removeAll();
            frame.add(new LoginPage(frame));
            frame.revalidate();
            frame.repaint();
        });

        add(stats, BorderLayout.CENTER);
        add(restartButton, BorderLayout.SOUTH);
    }
}
