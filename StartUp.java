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

        try{
            JavaSQL.conn.close();
            System.out.println("Finished running main. Closed DB connection successfully.\n");
        } catch (SQLException ex){
            System.out.println("ERROR encountered in closing DB connection.");
            System.out.println(ex.getMessage());
        }
    }
}
