import javax.swing.SwingUtilities;
import windows.MainNavigator;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainNavigator().navigate("login"));
    }
}

