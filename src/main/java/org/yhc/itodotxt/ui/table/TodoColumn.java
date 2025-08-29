package org.yhc.itodotxt.ui.table;

import org.yhc.itodotxt.util.TodoTxtBundle;
import org.yhc.itodotxt.ui.table.editor.DateCellEditor;
import org.yhc.itodotxt.ui.table.editor.PriorityCellEditor;

import javax.swing.table.TableCellEditor;

import static javax.swing.SwingConstants.CENTER;
import static javax.swing.SwingConstants.LEFT;
import static org.yhc.itodotxt.util.TodoTxtBundle.message;

/**
 * @author Yahocen
 */
public enum TodoColumn {

    Status(0, "column.status", 5, null, CENTER),
    Priority(1,"column.priority", 5, new PriorityCellEditor(), CENTER),
    CreateDate(2,"column.create.date", 20, new DateCellEditor(), CENTER),
    CompletionDate(3,"column.completion.date", 20, new DateCellEditor(), CENTER),
    Description(4,"column.description", 500, null, LEFT),
    Projects(5, "column.projects", 100, null, LEFT),
    Contexts(6, "column.contexts", 100, null, LEFT),

    ;

    final int index;
    final String nameKey;
    final int width;
    final TableCellEditor editor;
    final int alignment;

    TodoColumn(int index, String nameKey, int width, TableCellEditor editor, int alignment) {
        this.index = index;
        this.nameKey = nameKey;
        this.width = width;
        this.editor = editor;
        this.alignment = alignment;
    }

    public static TodoColumn getColumn(int index) {
        for (TodoColumn column : TodoColumn.values()) {
            if (column.index == index) {
                return column;
            }
        }
        return Status;
    }

    public String getName() {
        return message(nameKey);
    }

}
