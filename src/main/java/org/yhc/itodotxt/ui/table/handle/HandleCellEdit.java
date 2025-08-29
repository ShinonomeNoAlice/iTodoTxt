package org.yhc.itodotxt.ui.table.handle;

import org.yhc.itodotxt.parser.TodoItem;
import org.yhc.itodotxt.ui.table.TodoColumn;
import org.yhc.itodotxt.ui.table.TodoTable;

import javax.swing.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author Yahocen
 */
public record HandleCellEdit(TodoTable table) {

    // 处理单元格编辑
    public void cellEdit(int row, int column) {
        int modelRow = table.convertRowIndexToModel(row);
        if (modelRow < 0 || modelRow >= table.getTableModel().getRowCount()) {
            return;
        }
        var item = table.getTableModel().getParentWindow().getTodoItems().get(modelRow);
        var value = table.getValueAt(row, column);
        switch (TodoColumn.getColumn(column)) {
            case TodoColumn.Priority:
                if (value == null || value.toString().trim().isEmpty()) {
                    item.setPriority(null);
                } else {
                    item.setPriority(value.toString().trim());
                }
                break;
            case TodoColumn.Description:
                if (value != null && !value.toString().trim().isEmpty()) {
                    item.setDescription(value.toString().trim());
                }
                break;
            case TodoColumn.CreateDate:
                parseDate(value).ifPresent(item::setCreationDate);
                break;
            case TodoColumn.CompletionDate:
                parseDate(value).ifPresent(date -> {
                    item.setCompletionDate(date);
                    item.setCompleted(true);
                });
                break;
            case TodoColumn.Projects:
                updateProjects(item, value);
                break;
            case TodoColumn.Contexts:
                updateContexts(item, value);
                break;
        }
        table.getTableModel().getParentWindow().updateTableModel();
        table.getTableModel().getParentWindow().saveToFile();
    }

    private Optional<LocalDate> parseDate(Object value) {
        if (value == null || value.toString().trim().isEmpty()) {
            return Optional.empty();
        }
        try {
            return Optional.of(LocalDate.parse(value.toString().trim()));
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(table, "日期格式不正确，请使用 YYYY-MM-DD 格式", "错误", JOptionPane.ERROR_MESSAGE);
            return Optional.empty();
        }
    }

    private void updateProjects(TodoItem item, Object value) {
        if (value == null || value.toString().trim().isEmpty()) {
            item.setProjects(List.of());
        } else {
            List<String> projects = Arrays.stream(value.toString().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            item.setProjects(projects);
        }
    }

    private void updateContexts(TodoItem item, Object value) {
        if (value == null || value.toString().trim().isEmpty()) {
            item.setContexts(List.of());
        } else {
            List<String> contexts = Arrays.stream(value.toString().split(","))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .collect(Collectors.toList());
            item.setContexts(contexts);
        }
    }

}
