
import java.awt.*;
import javax.swing.*;

public class App {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Pac-Man Game");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);

            CardLayout cardLayout = new CardLayout();
            JPanel mainPanel = new JPanel(cardLayout);

            // START MENU
            JPanel menuPanel = new JPanel();

            menuPanel.setBackground(Color.BLACK);
            menuPanel.setLayout(
                new BoxLayout(menuPanel, BoxLayout.Y_AXIS));

            menuPanel.setPreferredSize(
                new Dimension(608, 672));

            JLabel title = new JLabel("PAC-MAN");

            title.setFont(new Font("Arial", Font.BOLD, 55));
            title.setForeground(Color.YELLOW);
            title.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel subtitle = new JLabel("WELCOME TO THE GAME");

            subtitle.setFont(new Font("Arial", Font.BOLD, 16));
            subtitle.setForeground(Color.WHITE);
            subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

            JButton playButton = createButton("PLAY GAME");
            JButton instructionsButton = createButton("INSTRUCTIONS");
            JButton exitButton = createButton("EXIT");

            menuPanel.add(Box.createVerticalGlue());
            menuPanel.add(title);
            menuPanel.add(Box.createRigidArea(new Dimension(0, 15)));
            menuPanel.add(subtitle);
            menuPanel.add(Box.createRigidArea(new Dimension(0, 55)));
            menuPanel.add(playButton);
            menuPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            menuPanel.add(instructionsButton);
            menuPanel.add(Box.createRigidArea(new Dimension(0, 20)));
            menuPanel.add(exitButton);
            menuPanel.add(Box.createVerticalGlue());

            // PLAY BUTTON
            playButton.addActionListener(e -> {

                // Remove previous game panel if present
                for (Component component : mainPanel.getComponents()) {
                    if ("GAME".equals(component.getName())) {
                        mainPanel.remove(component);
                        break;
                    }
                }

                PacMan pacmanGame = new PacMan(() -> {
                    cardLayout.show(mainPanel, "MENU");
                });

                pacmanGame.setName("GAME");

                mainPanel.add(pacmanGame, "GAME");

                cardLayout.show(mainPanel, "GAME");

                SwingUtilities.invokeLater(
                    pacmanGame::requestFocusInWindow
                );
            });

            // INSTRUCTIONS BUTTON
            instructionsButton.addActionListener(e -> {

                JOptionPane.showMessageDialog(
                    frame,
                    "PAC-MAN INSTRUCTIONS\n\n"
                    + "1. Use arrow keys to move Pac-Man.\n"
                    + "2. Collect food to increase your score.\n"
                    + "3. Avoid the ghosts.\n"
                    + "4. You have 3 lives.\n"
                    + "5. Collect all food to win the game.\n"
                    + "6. Select Play Again or Main Menu after the game ends.",
                    "How to Play",
                    JOptionPane.INFORMATION_MESSAGE
                );
            });

            // EXIT BUTTON
            exitButton.addActionListener(e -> System.exit(0));

            mainPanel.add(menuPanel, "MENU");

            frame.add(mainPanel);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            cardLayout.show(mainPanel, "MENU");
        });
    }

    // BUTTON DESIGN
    private static JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setForeground(Color.YELLOW);
        button.setBackground(new Color(35, 35, 150));

        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.setPreferredSize(new Dimension(250, 50));
        button.setMaximumSize(new Dimension(250, 50));

        return button;
    }
}
