package org.yhc.itodotxt.ui;

import com.intellij.openapi.ui.ComboBox;
import com.intellij.ui.components.JBLabel;
import com.intellij.ui.components.JBPanel;
import com.intellij.ui.components.JBTextField;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

import static org.yhc.itodotxt.util.TodoTxtBundle.message;

/**
 * @author Yahocen
 */
public class SearchPanel extends JBPanel<SearchPanel> {

    private JBTextField searchField;
    private ComboBox<String> statusFilter;
    private ComboBox<String> priorityFilter;
    private ComboBox<String> contextFilter;
    private ComboBox<String> projectFilter;

    public SearchPanel(Runnable filterCallback) {
        setupUI(filterCallback);
    }

    private void setupUI(Runnable filterCallback) {
        this.setLayout(new FlowLayout(FlowLayout.LEFT));
        searchField = new JBTextField(15);
        searchField.setToolTipText(message("search.tooltip"));

        // 根据需求文档改进状态筛选选项
        statusFilter = new ComboBox<>(new String[]{message("filter.all"), message("filter.pending"), message("filter.completed")});
        // 根据需求文档改进优先级筛选选项，支持更多优先级
        priorityFilter = new ComboBox<>(new String[]{message("filter.all"), "A-C", "D-F", "G-I", "J-L", "M-O", "P-R", "S-U", "V-X", "Y-Z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", message("filter.no.priority")});
        // 添加上下文和项目筛选器
        contextFilter = new ComboBox<>(new String[]{message("filter.all")});
        projectFilter = new ComboBox<>(new String[]{message("filter.all")});

        this.add(new JBLabel(message("label.description")));
        this.add(searchField);
        this.add(new JBLabel(message("label.status")));
        this.add(statusFilter);
        this.add(new JBLabel(message("label.priority")));
        this.add(priorityFilter);
        this.add(new JBLabel(message("label.project")));
        this.add(projectFilter);
        this.add(new JBLabel(message("label.context")));
        this.add(contextFilter);

        // 添加事件监听器
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                filterCallback.run();
            }
        });

        statusFilter.addActionListener(e -> filterCallback.run());
        priorityFilter.addActionListener(e -> filterCallback.run());
        contextFilter.addActionListener(e -> filterCallback.run());
        projectFilter.addActionListener(e -> filterCallback.run());
    }

    public String getSearchText() {
        return searchField.getText();
    }

    public String getStatusFilter() {
        return (String) statusFilter.getSelectedItem();
    }

    public String getPriorityFilter() {
        return (String) priorityFilter.getSelectedItem();
    }

    public String getContextFilter() {
        return (String) contextFilter.getSelectedItem();
    }

    public String getProjectFilter() {
        return (String) projectFilter.getSelectedItem();
    }

    public void updateContexts(List<String> contexts) {
        contextFilter.removeAllItems();
        contextFilter.addItem(message("filter.all"));
        for (String context : contexts) {
            contextFilter.addItem(context);
        }
    }

    public void updateProjects(List<String> projects) {
        projectFilter.removeAllItems();
        projectFilter.addItem(message("filter.all"));
        for (String project : projects) {
            projectFilter.addItem(project);
        }
    }
}
