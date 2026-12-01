import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Start screen for the unpaid internship application.
 */
public class StartScreen extends JPanel {

    private JPanel titlePanel;
    private JLabel titleLabel;
    private JPanel inputPanel;
    private JButton startButton;
    private final MainView mainView;

    public StartScreen(MainView mainView) {
        this.mainView = mainView;
        initComponents();
    }

    private void initComponents() {
        setBackground(MainView.BACKGROUND_COLOR);
        setPreferredSize(new Dimension(MainView.WIDTH, MainView.HEIGHT));
        setLayout(new BorderLayout());

        titleLabel = new JLabel("Unpaid Internship App", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Calibri", Font.PLAIN, 48));
        titleLabel.setForeground(MainView.TEXT_COLOR);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        titlePanel = new JPanel();
        titlePanel.setBackground(MainView.BACKGROUND_COLOR);
        titlePanel.setPreferredSize(new Dimension(MainView.WIDTH, 170));
        titlePanel.setLayout(new BorderLayout());
        titlePanel.add(titleLabel, BorderLayout.CENTER);

        startButton = new JButton("Press Start");
        startButton.setBackground(MainView.BACKGROUND_COLOR);
        startButton.setFont(new Font("Calibri", Font.PLAIN, 18));
        startButton.setForeground(MainView.TEXT_COLOR);
        startButton.setBorder(BorderFactory.createLineBorder(MainView.BORDER_COLOR, 2));
        startButton.setFocusPainted(false);
        startButton.addActionListener(e -> startButtonActionPerformed());

        inputPanel = new JPanel();
        inputPanel.setBackground(MainView.BACKGROUND_COLOR);
        inputPanel.setLayout(new GridBagLayout());
        inputPanel.add(startButton);

        add(titlePanel, BorderLayout.NORTH);
        add(inputPanel, BorderLayout.CENTER);
    }

    private void startButtonActionPerformed() {
        mainView.showScreen("TableView");
    }
}