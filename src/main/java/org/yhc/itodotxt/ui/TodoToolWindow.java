package org.yhc.itodotxt.ui;

import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.openapi.fileEditor.FileEditorManager;
import com.intellij.openapi.command.WriteCommandAction;
import com.intellij.ui.components.JBScrollPane;
import org.jetbrains.annotations.NotNull;
import org.yhc.itodotxt.parser.TodoItem;
import org.yhc.itodotxt.parser.TodoParser;
import org.yhc.itodotxt.ui.table.TodoTable;
import org.yhc.itodotxt.util.VFileUtil;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.yhc.itodotxt.util.TodoTxtBundle.message;

/**
 * @author Yahocen
 */
public class TodoToolWindow extends JPanel {

    private TodoTable todoTable;
    private final List<TodoItem> todoItems;
    private VirtualFile currentFile;
    private SearchPanel searchPanel;
    private StatusLabel statusLabel;

    public TodoToolWindow(@NotNull VirtualFile todoFile) {
        super(new BorderLayout());
        this.currentFile = todoFile;
        this.todoItems = new ArrayList<>();
        createUIComponents();
        setupUI();
    }

    private void createUIComponents() {
        // 创建过滤面板
        searchPanel = new SearchPanel(this::applyFilters);

        // 创建主表格
        todoTable = new TodoTable(this);

        // 将右键菜单添加到表格中
        todoTable.setComponentPopupMenu(new ContextMenu(this));

        // 创建状态栏
        JPanel statusPanel = new JPanel(new BorderLayout());
        statusLabel = new StatusLabel();
        statusPanel.add(statusLabel, BorderLayout.WEST);

        // 组装界面
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(searchPanel, BorderLayout.CENTER);

        this.add(topPanel, BorderLayout.NORTH);
        this.add(new JBScrollPane(todoTable), BorderLayout.CENTER);
        this.add(statusPanel, BorderLayout.SOUTH);
    }

    public void addTodoItem() {
        String description = JOptionPane.showInputDialog(this, message("dialog.add.task.description"));
        if (description != null && !description.trim().isEmpty()) {
            TodoItem newItem = new TodoItem(description.trim());
            // 设置创建日期为当前日期
            newItem.setCreationDate(java.time.LocalDate.now());
            todoItems.add(newItem);
            updateTableModel();
            saveToFile();
        }
    }

    public void deleteTodoItem() {
        int modelRow = todoTable.getSelectedModelRow();
        if (modelRow >= 0 && modelRow < todoItems.size()) {
            int result = JOptionPane.showConfirmDialog(this, message("table.contextmenu.confirm.delete.message"), message("table.contextmenu.confirm.delete"), JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.YES_OPTION) {
                todoItems.remove(modelRow);
                updateTableModel();
                saveToFile();
            }
        } else {
            JOptionPane.showMessageDialog(this, message("table.contextmenu.select.item"));
        }
    }

    /**
     * 完成任务
     */
    public void completeTodoItem() {
        int modelRow = todoTable.getSelectedModelRow();
        if (modelRow >= 0 && modelRow < todoItems.size()) {
            TodoItem item = todoItems.get(modelRow);
            item.setCompleted(!item.isCompleted());
            // 设置完成日期
            if (item.isCompleted()) {
                item.setCompletionDate(java.time.LocalDate.now());
            } else {
                item.setCompletionDate(null);
            }
            updateTableModel();
            saveToFile();
        } else {
            JOptionPane.showMessageDialog(this, message("table.contextmenu.select.item.complete"));
        }
    }

    public void updateTableModel() {
        // 更新表格数据
        todoTable.getTableModel().updateTableModel(todoItems);
        // 更新上下文和项目筛选器
        updateContextsAndProjects();
        // 更新状态栏
        updateStatusBar();
    }

    private void updateStatusBar() {
        statusLabel.updateStatus(todoItems);
    }

    private void updateContextsAndProjects() {
        Set<String> contexts = new HashSet<>();
        Set<String> projects = new HashSet<>();

        for (TodoItem item : todoItems) {
            contexts.addAll(item.getContexts());
            projects.addAll(item.getProjects());
        }

        searchPanel.updateContexts(new ArrayList<>(contexts));
        searchPanel.updateProjects(new ArrayList<>(projects));
    }

    private void applyFilters() {
        todoTable.applyFilters(todoItems, searchPanel);
        // 根据需求文档，过滤时也需要更新状态栏统计信息
        updateStatusBar();
    }

    private void loadFromFile() {
        // 获取当前打开的todo.txt文件
        VFileUtil.findProject(currentFile).ifPresent(project -> {
            VirtualFile[] openFiles = FileEditorManager.getInstance(project).getOpenFiles();
            for (VirtualFile file : openFiles) {
                if ("todo.txt".equals(file.getName())) {
                    currentFile = file;
                    break;
                }
            }
            if (currentFile != null) {
                try {
                    String content = new String(currentFile.contentsToByteArray(), StandardCharsets.UTF_8);
                    String[] lines = content.split("\n");
                    todoItems.clear();

                    for (String line : lines) {
                        if (!line.trim().isEmpty() && !line.startsWith("#")) {
                            TodoItem item = TodoParser.parse(line);
                            todoItems.add(item);
                        }
                    }

                    updateTableModel();
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(this, message("dialog.error.read") + e.getMessage());
                }
            }
        });
    }

    public void saveToFile() {
        if (currentFile == null) {
            return;
        }
        VFileUtil.findProject(currentFile).ifPresent(project -> WriteCommandAction.runWriteCommandAction(project, () -> {
            try {
                StringBuilder content = new StringBuilder();
                content.append("# Todo.txt file\n");
                content.append("# Format: (Priority) CreationDate TaskDescription +Project @Context key:value\n");
                content.append("# Example:\n");
                content.append("# (A) 2025-01-01 Complete the project documentation +Documentation @Work due:2025-02-01\n\n");

                for (TodoItem item : todoItems) {
                    content.append(TodoParser.serialize(item)).append("\n");
                }

                currentFile.setBinaryContent(content.toString().getBytes(StandardCharsets.UTF_8));
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, message("dialog.error.save") + e.getMessage());
            }
        }));
    }

    private void setupUI() {
        loadFromFile();
    }

    // 提供对todoItems的访问方法
    public List<TodoItem> getTodoItems() {
        return todoItems;
    }

    public TodoTable getTodoTable() {
        return todoTable;
    }

}
