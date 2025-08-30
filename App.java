import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class App extends JFrame {
    public App() {
        setTitle("Snake Game");
        setSize(600, 600); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        StartPanel startPanel = new StartPanel();
        add(startPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new App();
    }
}

class StartPanel extends JPanel {
    private JButton startButton;
    private JLabel titleLabel;

    public StartPanel() {
        setLayout(null);

        int panelWidth = 600;
        int panelHeight = 600;

       
        titleLabel = new JLabel("SNAKE GAME", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 40));
        titleLabel.setForeground(new Color(224, 255, 255)); 
        titleLabel.setBounds((panelWidth - 300) / 2, 180, 300, 50);
        add(titleLabel);


        startButton = new JButton("Start Game") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(131, 58, 180), getWidth(), getHeight(), new Color(253, 29, 29));
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 40, 40);
                super.paintComponent(g2);
                g2.dispose();
            }

            @Override
            protected void paintBorder(Graphics g) {}
        };

        startButton.setFocusPainted(false);
        startButton.setContentAreaFilled(false);
        startButton.setOpaque(false);
        startButton.setForeground(new Color(25, 25, 112)); 
        startButton.setFont(new Font("Arial", Font.BOLD, 18));
        startButton.setBounds((panelWidth - 200) / 2, 260, 200, 50);

        startButton.addActionListener(e -> {
            JFrame gameFrame = new JFrame("Snake Game");
            gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            gameFrame.setContentPane(new SnakeGame(600, 600)); 
            gameFrame.pack();
            gameFrame.setLocationRelativeTo(null);
            gameFrame.setVisible(true);
            SwingUtilities.getWindowAncestor(this).dispose();
        });

        add(startButton);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        GradientPaint gp = new GradientPaint(0, 0, new Color(131, 58, 180), getWidth(), getHeight(), new Color(252, 176, 69));
        g2.setPaint(gp);
        g2.fillRect(0, 0, getWidth(), getHeight());
    }
}
