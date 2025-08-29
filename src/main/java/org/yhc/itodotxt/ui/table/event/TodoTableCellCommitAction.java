package org.yhc.itodotxt.ui.table.event;

import org.yhc.itodotxt.ui.table.TodoTable;

import javax.swing.*;
import java.awt.event.ActionEvent;

/**
 * @author Yahocen
 */
public class TodoTableCellCommitAction extends AbstractAction {

    private final TodoTable table;

    public TodoTableCellCommitAction(TodoTable table) {
        this.table = table;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        var editor = table.getCellEditor();
        if (editor != null) {
            // 调用后会自动触发 editingStopped 方法
            editor.stopCellEditing();
        }
    }

}
