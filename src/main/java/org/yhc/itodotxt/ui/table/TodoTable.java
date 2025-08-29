package org.yhc.itodotxt.ui.table;

import com.intellij.ui.table.JBTable;
import org.yhc.itodotxt.parser.Metadata;
import org.yhc.itodotxt.parser.TodoItem;
import org.yhc.itodotxt.ui.SearchPanel;
import org.yhc.itodotxt.ui.TodoToolWindow;
import org.yhc.itodotxt.ui.table.event.TodoTableCellCommitAction;
import org.yhc.itodotxt.ui.table.event.TodoTableMouseAdapter;
import org.yhc.itodotxt.ui.table.handle.HandleCellEdit;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.util.List;
import java.util.Optional;

/**
 * @author Yahocen
 */
public class TodoTable extends JBTable {

    protected TodoTableModel tableModel;
    protected TodoTableRowSorter tableSorter;
    protected HandleCellEdit handleCellEdit;

    public TodoTable(TodoToolWindow parentWindow) {
        this.tableModel = new TodoTableModel(parentWindow);
        this.setModel(tableModel);
        this.tableSorter = new TodoTableRowSorter(tableModel);
        this.setRowSorter(tableSorter);
        this.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        this.getTableHeader().setReorderingAllowed(false);
        // 设置表格模型
        this.updateTableModel();
        // 添加鼠标双击监听器，实现按列双击编辑功能
        this.addMouseListener(new TodoTableMouseAdapter(this));
        // 绑定Enter键确认编辑
        this.getInputMap(JTable.WHEN_ANCESTOR_OF_FOCUSED_COMPONENT).put(KeyStroke.getKeyStroke("ENTER"), "commit");
        // 添加编辑完成后的处理
        this.getActionMap().put("commit", new TodoTableCellCommitAction(this));
        // 添加单元格编辑完成处理
        this.handleCellEdit = new HandleCellEdit(this);
        
        // 添加鼠标悬停提示
        this.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                int row = rowAtPoint(e.getPoint());
                int column = columnAtPoint(e.getPoint());
                if (row >= 0 && column >= 0) {
                    int modelRow = convertRowIndexToModel(row);
                    TodoItem item = parentWindow.getTodoItems().get(modelRow);
                    String tip = generateTooltipText(item);
                    setToolTipText(tip);
                }
            }
        });
    }
    
    private String generateTooltipText(TodoItem item) {
        StringBuilder sb = new StringBuilder();
        sb.append("<html><b>任务详情:</b><br/>");
        sb.append("描述: ").append(item.getDescription() != null ? item.getDescription() : "").append("<br/>");
        
        if (!item.getProjects().isEmpty()) {
            sb.append("项目: ").append(String.join(", ", item.getProjects())).append("<br/>");
        }
        
        if (!item.getContexts().isEmpty()) {
            sb.append("上下文: ").append(String.join(", ", item.getContexts())).append("<br/>");
        }
        
        if (!item.getMetadata().isEmpty()) {
            sb.append("元数据:<br/>");
            for (Metadata meta : item.getMetadata()) {
                sb.append("&nbsp;&nbsp;").append(meta.getKey()).append(": ").append(meta.getValue()).append("<br/>");
            }
        }
        
        sb.append("</html>");
        return sb.toString();
    }
    
    /**
     * 处理单元格编辑完成事件
     * 由绑定Enter键自动触发
     */
    @Override
    public void editingStopped(ChangeEvent e) {
        // 先获取当前编辑的行和列
        int row = getEditingRow();
        int column = getEditingColumn();
        // 退出编辑模式，退出后就无法获取列数据
        super.editingStopped(e);
        if (row >= 0 && column >= 0) {
            handleCellEdit.cellEdit(row, column);
        }
    }
    
    public void applyFilters(List<TodoItem> todoItems, SearchPanel searchPanel) {
        tableSorter.applyFilters(todoItems, searchPanel);
    }

    public int getSelectedModelRow() {
        int selectedRow = this.getSelectedRow();
        if (selectedRow >= 0) {
            return this.convertRowIndexToModel(selectedRow);
        }
        return -1;
    }

    public Optional<TodoItem> getSelectedTodoItem() {
        int selectedModelIndex = getSelectedModelRow();
        if (selectedModelIndex >= 0) {
            return Optional.ofNullable(((TodoTableModel) getModel()).getParentWindow().getTodoItems().get(selectedModelIndex));
        }
        return Optional.empty();
    }

    public TodoTableModel getTableModel() {
        return tableModel;
    }

    private void updateTableModel() {
        var columnModel = this.getColumnModel();
        for (TodoColumn tc : TodoColumn.values()) {
            var column = columnModel.getColumn(tc.index);
            //设置列宽
            column.setPreferredWidth(tc.width);
            //设置编辑器
            column.setCellEditor(tc.editor);
            //对齐方式
            var renderer = new DefaultTableCellRenderer();
            renderer.setHorizontalAlignment(tc.alignment);
            column.setCellRenderer(renderer);
            // 为表头设置相同的对齐方式
            column.setHeaderRenderer(renderer);
        }
    }

}
