package ui.components;

import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import ui.themes.BaseTheme;

/** Tabla de notas. Aquí vive toda la lógica que lee o modifica los datos. */
public class MyTable extends JTable {
    private static final int GRADE_COLUMN = 1;

    private final DefaultTableModel model;

    public MyTable() {
        // Las celdas no son editables directamente
        model = new DefaultTableModel(new Object[] { "Subject", "Grade" }, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        setModel(model);
        setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        setRowHeight(28);
        setFont(BaseTheme.FONT);
        setForeground(BaseTheme.TEXT);
        setBackground(BaseTheme.PANEL);
        setSelectionBackground(BaseTheme.TABLE_SELECTION);
        setSelectionForeground(BaseTheme.TEXT);
        setGridColor(BaseTheme.BORDER);
        getTableHeader().setFont(BaseTheme.FONT_BOLD);
        getTableHeader().setBackground(BaseTheme.TABLE_HEADER);
        getTableHeader().setForeground(BaseTheme.TEXT_LIGHT);

        loadSampleData();
    }

    /** Datos de prueba (promedio = 72.80). */
    private void loadSampleData() {
        addRow("Math", 85);
        addRow("Science", 72);
        addRow("History", 64);
        addRow("English", 78);
        addRow("Physics", 65);
    }

    /** Agrega una fila. La nota se guarda como Integer. */
    public void addRow(String subject, int grade) {
        model.addRow(new Object[] { subject, grade });
    }

    /** @return true si borró una fila, false si no había ninguna seleccionada. */
    public boolean removeSelectedRow() {
        int viewRow = getSelectedRow();
        if (viewRow == -1) {
            return false;
        }
        model.removeRow(convertRowIndexToModel(viewRow));
        return true;
    }

    /** @return el promedio de las notas, o 0 si la tabla está vacía. */
    public double getAverage() {
        int count = model.getRowCount();
        if (count == 0) {
            return 0; // evita dividir entre cero
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += (Integer) model.getValueAt(i, GRADE_COLUMN);
        }
        return sum / count;
    }

    public boolean isEmpty() {
        return model.getRowCount() == 0;
    }
}
