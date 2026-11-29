package ui.components;

import java.awt.LayoutManager;
import javax.swing.JPanel;
import ui.themes.BaseTheme;

public class MyPanel extends JPanel {
    public MyPanel() {
        setBackground(BaseTheme.BACKGROUND);
    }

    public MyPanel(LayoutManager layout) {
        super(layout);
        setBackground(BaseTheme.BACKGROUND);
    }
}
