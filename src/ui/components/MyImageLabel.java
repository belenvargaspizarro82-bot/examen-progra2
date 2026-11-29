package ui.components;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import ui.themes.BaseTheme;

/** Etiqueta que muestra una imagen (si existe) o un texto de respaldo. */
public class MyImageLabel extends JLabel {
    public MyImageLabel(String resourcePath, String fallbackText) {
        super(fallbackText, CENTER);
        setFont(BaseTheme.FONT_TITLE);
        setForeground(BaseTheme.PRIMARY);
        java.net.URL url = getClass().getResource(resourcePath);
        if (url != null) {
            setIcon(new ImageIcon(url));
            setText("");
        }
    }
}

