
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.HashMap;
import javax.swing.JFrame;
import javax.swing.JPanel;

/** 
 * Purpose: Main view class that holds all the screens via a JPanel CardLayout.
*/
public class MainView extends JFrame {
    private final CardLayout cardLayout;
    private final JPanel mainPanel;
    private final HashMap<String, JPanel> panels;
    
    public static final int WIDTH = 1001;
    public static final int HEIGHT = 657;
    public static final Color BACKGROUND_COLOR = new Color(7, 3, 53);
    public static final Color TEXT_COLOR = new Color(204, 167, 22);
    public static final Color BORDER_COLOR = new Color(176, 95, 11);

    public MainView(String name) {
        super(name);
        this.cardLayout = new CardLayout();
        this.mainPanel = new JPanel(cardLayout);
        this.panels = new HashMap<>();

        addScreen("StartScreen", new StartScreen(this));
        addScreen("TableView", new TableView());

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                JavaSQL.closeDB();
                System.exit(0);
            }
        });

    }

    private void addScreen(String name, JPanel screen) {
        panels.put(name, screen);
        mainPanel.add(screen, name);
    }

    public void showScreen(String name) {
        cardLayout.show(mainPanel, name);
        mainPanel.revalidate();
        mainPanel.repaint();
    }

    public JPanel getScreen(String name) {
        return this.panels.getOrDefault(name,null);
    }

    public void load() {
         //Configures the frame 
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setLocationRelativeTo(null);
        setResizable(true);
        requestFocusInWindow();
        setVisible(true);
    }
}