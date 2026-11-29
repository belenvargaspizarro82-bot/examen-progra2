package ui.components;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import ui.themes.BaseTheme;

public class MyButton extends JButton {
    private final Color normal;
    private final Color hover;

    public MyButton(String text) {
        this(text, BaseTheme.PRIMARY, BaseTheme.PRIMARY_HOVER);
    }

    public MyButton(String text, Color normal, Color hover) {
        super(text);
        this.normal = normal;
        this.hover = hover;
        setFont(BaseTheme.FONT_BOLD);
        setForeground(BaseTheme.TEXT_LIGHT);
        setBackground(normal);
        setOpaque(true);
        setContentAreaFilled(true);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        addMouseListener(new MouseAdapter() {
            @Override public void mouseEntered(MouseEvent e) { setBackground(MyButton.this.hover); }
            @Override public void mouseExited(MouseEvent e) { setBackground(MyButton.this.normal); }
        });
    }
}
