package ui.components;

import javax.swing.BorderFactory;
import javax.swing.JPasswordField;
import ui.themes.BaseTheme;

public class MyPasswordField extends JPasswordField {
    public MyPasswordField(int columns) {
        super(columns);
        setFont(BaseTheme.FONT);
        setForeground(BaseTheme.TEXT);
        setBackground(BaseTheme.PANEL);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BaseTheme.BORDER),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
    }
}

