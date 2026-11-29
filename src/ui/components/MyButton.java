package ui.components;

import javax.swing.JButton;
import ui.themes.BaseTheme;

public class MyButton extends JButton {
    public MyButton(String text) {
        super(text);
        setFont(BaseTheme.TEXT_FONT);
        setForeground(BaseTheme.BUTTON_TEXT);
        setBackground(BaseTheme.PRIMARY);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(true);
        setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        setMargin(new java.awt.Insets(8, 14, 8, 14));
    }
}
