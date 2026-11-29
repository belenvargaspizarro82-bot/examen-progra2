package ui.components;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JTextField;
import ui.themes.BaseTheme;

public class MyTextField extends JTextField {
    private final String placeholder;

    public MyTextField(int columns) {
        this(columns, "");
    }

    /** Campo de texto con un texto de ayuda gris, como [ Materia ] o [ Nota ]. */
    public MyTextField(int columns, String placeholder) {
        super(columns);
        this.placeholder = placeholder;
        setFont(BaseTheme.FONT);
        setForeground(BaseTheme.TEXT);
        setBackground(BaseTheme.PANEL);
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BaseTheme.BORDER),
                BorderFactory.createEmptyBorder(6, 8, 6, 8)));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (getText().isEmpty() && !placeholder.isEmpty()) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setColor(BaseTheme.TEXT_HINT);
            g2.setFont(getFont());
            int x = getInsets().left;
            int y = (getHeight() - g2.getFontMetrics().getHeight()) / 2 + g2.getFontMetrics().getAscent();
            g2.drawString(placeholder, x, y);
            g2.dispose();
        }
    }
}
