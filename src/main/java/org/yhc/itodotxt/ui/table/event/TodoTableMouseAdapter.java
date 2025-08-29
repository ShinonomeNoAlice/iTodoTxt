package org.yhc.itodotxt.ui.table.event;

import org.yhc.itodotxt.ui.table.TodoTable;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 * @author Yahocen
 */
public class TodoTableMouseAdapter extends MouseAdapter {

    private final TodoTable table;

    public TodoTableMouseAdapter(TodoTable table) {
        this.table = table;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getClickCount() == 2) {
            int row = table.rowAtPoint(e.getPoint());
            int col = table.columnAtPoint(e.getPoint());
            if (row >= 0 && col >= 0) {
                if (col == 0) {
                    // 状态列特殊处理，双击完成任务
                    table.getTableModel().getParentWindow().completeTodoItem();
                } else {
                    table.editCellAt(row, col);
                    if (table.getEditorComponent() != null) {
                        table.getEditorComponent().requestFocus();
                    }
                }
            }
        }
    }

}
