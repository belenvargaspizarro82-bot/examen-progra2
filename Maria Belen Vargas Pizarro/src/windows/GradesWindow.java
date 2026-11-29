package windows;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import ui.components.MyButton;
import ui.components.MyPanel;
import ui.components.MyTable;
import ui.components.MyTextField;
import ui.themes.BaseTheme;

/**
 * Distribución (igual que en el enunciado):
 *
 *   CENTER: tabla (Subject | Grade)
 *   SOUTH:  fila 1 -> [ Materia ] [ Nota ] [ Agregar ]
 *           fila 2 -> [ Borrar ] [ Promedio ]            Promedio: 72.80
 */
public class GradesWindow extends JFrame {

    private final MyTable table;
    private final MyTextField subjectField;
    private final MyTextField gradeField;
    private final JLabel averageLabel;

    public GradesWindow(MainNavigator navigator) {
        setTitle("Notas");
        setSize(640, 480);
        setMinimumSize(new Dimension(560, 360));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        MyPanel panel = new MyPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        // ---- CENTRO: tabla ----
        table = new MyTable();
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(BaseTheme.BORDER));
        scroll.getViewport().setBackground(BaseTheme.PANEL);
        panel.add(scroll, BorderLayout.CENTER);

        // ---- SUR, fila 1: [ Materia ] [ Nota ] [ Agregar ] ----
        subjectField = new MyTextField(14, "Materia");
        gradeField = new MyTextField(6, "Nota");
        MyButton addButton = new MyButton("Agregar");

        MyPanel formRow = new MyPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        formRow.add(subjectField);
        formRow.add(gradeField);
        formRow.add(addButton);

        // ---- SUR, fila 2: [ Borrar ] [ Promedio ]        Promedio: 72.80 ----
        MyButton deleteButton = new MyButton("Borrar", BaseTheme.DANGER, BaseTheme.DANGER_HOVER);
        MyButton averageButton = new MyButton("Promedio");
        averageLabel = new JLabel("Promedio: -");
        averageLabel.setFont(BaseTheme.FONT_BOLD);
        averageLabel.setForeground(BaseTheme.TEXT);

        MyPanel buttonsLeft = new MyPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        buttonsLeft.add(deleteButton);
        buttonsLeft.add(averageButton);

        MyPanel actionRow = new MyPanel(new BorderLayout());
        actionRow.add(buttonsLeft, BorderLayout.WEST);
        actionRow.add(averageLabel, BorderLayout.EAST);

        MyPanel bottom = new MyPanel(new BorderLayout(0, 4));
        bottom.add(formRow, BorderLayout.NORTH);
        bottom.add(actionRow, BorderLayout.SOUTH);
        panel.add(bottom, BorderLayout.SOUTH);

        // ---- Eventos (en el orden de las tareas) ----
        addButton.addActionListener(e -> addGrade());        // Tarea 1
        deleteButton.addActionListener(e -> deleteGrade());  // Tarea 2
        averageButton.addActionListener(e -> updateAverage()); // Tarea 3

        add(panel);
        updateAverage(); // muestra el promedio inicial
    }

    /** Tarea 1: valida y agrega una nota. */
    private void addGrade() {
        String subject = subjectField.getText().trim();
        String gradeText = gradeField.getText().trim();

        if (subject.isEmpty()) {
            showError("La materia no puede estar vacía.");
            return;
        }

        int grade;
        try {
            grade = Integer.parseInt(gradeText);
        } catch (NumberFormatException ex) {
            showError("La nota debe ser un número entero.");
            return;
        }

        if (grade < 0 || grade > 100) {
            showError("La nota debe estar entre 0 y 100.");
            return;
        }

        table.addRow(subject, grade);
        subjectField.setText("");
        gradeField.setText("");
        subjectField.requestFocusInWindow();
        updateAverage(); // extra: promedio automático
    }

    /** Tarea 2: borra la fila seleccionada. */
    private void deleteGrade() {
        if (!table.removeSelectedRow()) {
            JOptionPane.showMessageDialog(this, "Selecciona una fila para borrar.",
                    "Aviso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        updateAverage(); // extra: promedio automático
    }

    /** Tarea 3: muestra el promedio con dos decimales. */
    private void updateAverage() {
        if (table.isEmpty()) {
            averageLabel.setText("No hay notas");
        } else {
            averageLabel.setText("Promedio: " + String.format(Locale.US, "%.2f", table.getAverage()));
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
