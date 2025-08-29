package org.yhc.itodotxt.ui.table;

import org.yhc.itodotxt.parser.TodoItem;
import org.yhc.itodotxt.ui.SearchPanel;

import javax.swing.*;
import java.util.List;

/**
 * @author Yahocen
 */
public class TodoTableRowSorter extends javax.swing.table.TableRowSorter<TodoTableModel> {

    public TodoTableRowSorter(TodoTableModel model) {
        super(model);
    }

    public void applyFilters(List<TodoItem> todoItems, SearchPanel searchPanel) {
        RowFilter<TodoTableModel, Object> rf = new RowFilter<>() {
            @Override
            public boolean include(Entry<? extends TodoTableModel, ?> entry) {
                int modelRow = (int) entry.getIdentifier();
                TodoItem item = todoItems.get(modelRow);

                // 搜索过滤
                String searchText = searchPanel.getSearchText().toLowerCase().trim();
                if (!searchText.isEmpty()) {
                    String description = item.getDescription() != null ? item.getDescription().toLowerCase() : "";
                    if (!description.contains(searchText)) {
                        return false;
                    }
                }

                // 状态过滤
                String status = searchPanel.getStatusFilter();
                if ("已完成".equals(status) && !item.isCompleted()) {
                    return false;
                }
                if ("未完成".equals(status) && item.isCompleted()) {
                    return false;
                }

                // 优先级过滤
                String priority = searchPanel.getPriorityFilter();
                if (!"全部".equals(priority)) {
                    if ("无优先级".equals(priority)) {
                        return item.getPriority() == null;
                    } else if (priority.contains("-")) {
                        // 处理范围搜索，例如 "A-C"
                        String[] range = priority.split("-");
                        if (range.length == 2) {
                            String start = range[0];
                            String end = range[1];
                            return item.getPriority() != null && item.getPriority().compareTo(start) >= 0 && item.getPriority().compareTo(end) <= 0;
                        }
                        return false;
                    } else {
                        return item.getPriority() != null && item.getPriority().equals(priority);
                    }
                }

                // 上下文过滤
                String context = searchPanel.getContextFilter();
                if (!"全部".equals(context)) {
                    if (item.getContexts().isEmpty()) {
                        return false;
                    }
                    if (!item.getContexts().contains(context)) {
                        return false;
                    }
                }

                // 项目过滤
                String project = searchPanel.getProjectFilter();
                if (!"全部".equals(project)) {
                    if (item.getProjects().isEmpty()) {
                        return false;
                    }
                    return item.getProjects().contains(project);
                }

                return true;
            }
        };

        this.setRowFilter(rf);
    }
}
