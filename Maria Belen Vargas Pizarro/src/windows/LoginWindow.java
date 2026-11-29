package windows;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import ui.components.MyButton;
import ui.components.MyImageLabel;
import ui.components.MyPanel;
import ui.components.MyPasswordField;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

public class LoginWindow extends JFrame {

    public LoginWindow(MainNavigator navigator) {
        setTitle("Login");
        setSize(380, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        MyPanel panel = new MyPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.insets = new Insets(6, 30, 6, 30);

        MyImageLabel logo = new MyImageLabel("/logo.png", "Notas");
        MyTextField userField = new MyTextField(15);
        MyPasswordField passField = new MyPasswordField(15);
        MyButton loginButton = new MyButton("Login");

        panel.add(logo, c);
        panel.add(label("Usuario"), c);
        panel.add(userField, c);
        panel.add(label("Contraseña"), c);
        panel.add(passField, c);
        c.insets = new Insets(18, 30, 6, 30);
        panel.add(loginButton, c);

        loginButton.addActionListener(e -> navigator.navigate("grades"));

        add(panel);
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text, SwingConstants.LEFT);
        l.setFont(BaseTheme.FONT);
        l.setForeground(BaseTheme.TEXT);
        return l;
    }
}
