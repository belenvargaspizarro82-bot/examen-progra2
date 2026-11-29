package windows;

import javax.swing.JFrame;

/** Cambia entre ventanas según el nombre de la ruta. */
public class MainNavigator {
    private JFrame current;

    public void navigate(String route) {
        if (current != null) {
            current.dispose();
        }
        // Se usa equals() y no ==: == compara REFERENCIAS (si son el mismo objeto
        // en memoria), no el contenido. Dos String con el mismo texto pueden ser
        // objetos distintos (new String(...), getText(), concatenaciones...) y
        // == daría false aunque el texto sea igual. equals() compara el contenido.
        if ("login".equals(route)) {
            current = new LoginWindow(this);
        } else if ("grades".equals(route)) {
            current = new GradesWindow(this);
        } else {
            throw new IllegalArgumentException("Ruta desconocida: " + route);
        }
        current.setVisible(true);
    }
}
