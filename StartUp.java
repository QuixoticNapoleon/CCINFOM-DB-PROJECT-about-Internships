import java.sql.SQLException;
import javax.swing.SwingUtilities;

public class StartUp {
    public static void main(String[] args) {
        JavaSQL.connectDB();
        JavaSQL.ipUpdStatus();

        SwingUtilities.invokeLater(() -> {
            MainView view = new MainView("Unpaid Internship App");
            view.load();
        });
    }
}
