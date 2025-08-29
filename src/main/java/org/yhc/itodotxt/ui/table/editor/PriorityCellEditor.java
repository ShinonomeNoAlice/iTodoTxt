package org.yhc.itodotxt.ui.table.editor;

import com.intellij.openapi.ui.ComboBox;

import javax.swing.*;
import java.awt.*;

/**
 * 自定义优先级编辑器
 * @author Yahocen
 */
public class PriorityCellEditor extends DefaultCellEditor {

    private final ComboBox<String> comboBox;

    @SuppressWarnings("unchecked")
    public PriorityCellEditor() {
        super(new ComboBox<>());
        comboBox = (ComboBox<String>) getComponent();
        comboBox.addItem(""); // 无优先级
        for (char c = 'A'; c <= 'Z'; c++) {
            comboBox.addItem(String.valueOf(c));
        }
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        comboBox.setSelectedItem(value != null ? value.toString() : "");
        return comboBox;
    }

}