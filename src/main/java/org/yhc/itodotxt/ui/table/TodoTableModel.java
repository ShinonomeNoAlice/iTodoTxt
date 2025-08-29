package org.yhc.itodotxt.ui.table;

import org.yhc.itodotxt.parser.TodoItem;
import org.yhc.itodotxt.ui.TodoToolWindow;

import javax.swing.table.DefaultTableModel;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * @author Yahocen
 */
public class TodoTableModel extends DefaultTableModel {
    
    private final TodoToolWindow parentWindow;

    public TodoTableModel(TodoToolWindow parentWindow) {
        super(Arrays.stream(TodoColumn.values())
                .sorted(Comparator.comparingInt(c -> c.index))
                .map(TodoColumn::getName)
                .toArray(), 0);
        this.parentWindow = parentWindow;
    }

    @Override
    public boolean isCellEditable(int row, int column) {
        // 允许特定列编辑
        return column == 1 || column == 2 || column == 3 || column == 4 || column == 5 || column == 6;
    }

    public void updateTableModel(List<TodoItem> todoItems) {
        // 清空表格
        setRowCount(0);
        // 填充数据
        for (TodoItem item : todoItems) {
            Object[] rowData = new Object[TodoColumn.values().length];
            for (TodoColumn column : TodoColumn.values()) {
                switch (column) {
                    case Status:
                        rowData[column.index] = item.isCompleted() ? "✓" : "";
                        break;
                    case Priority:
                        rowData[column.index] = item.getPriority() != null ? item.getPriority() : "";
                        break;
                    case CompletionDate:
                        rowData[column.index] = item.getCompletionDate() != null ? item.getCompletionDate().toString() : "";
                        break;
                    case CreateDate:
                        rowData[column.index] = item.getCreationDate() != null ? item.getCreationDate().toString() : "";
                        break;
                    case Projects:
                        rowData[column.index] = String.join(", ", item.getProjects());
                        break;
                    case Contexts:
                        rowData[column.index] = String.join(", ", item.getContexts());
                        break;
                    case Description:
                        rowData[column.index] = item.getDescription() != null ? item.getDescription() : "";
                        break;
                }
            }
            addRow(rowData);
        }
    }
    
    public TodoToolWindow getParentWindow() {
        return parentWindow;
    }

}