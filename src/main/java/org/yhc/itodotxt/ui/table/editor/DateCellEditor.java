package org.yhc.itodotxt.ui.table.editor;

import com.intellij.ui.components.JBTextField;
import org.yhc.itodotxt.util.MyDatePicker;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * 自定义日期编辑器
 * @author Yahocen
 */
public class DateCellEditor extends DefaultCellEditor {

    private final JBTextField textField;
    private final JPanel panel;
    private LocalDate selectedDate;

    public DateCellEditor() {
        super(new JBTextField());
        textField = (JBTextField) getComponent();
        textField.setHorizontalAlignment(JTextField.CENTER);
        // 创建日期选择器按钮
        JButton datePickerButton = new JButton("...");
        datePickerButton.setPreferredSize(new Dimension(25, textField.getPreferredSize().height));
        datePickerButton.setFocusable(false);
        // 创建包含文本框和按钮的面板
        panel = new JPanel(new BorderLayout());
        panel.add(textField, BorderLayout.CENTER);
        panel.add(datePickerButton, BorderLayout.EAST);
        // 添加按钮点击事件
        datePickerButton.addActionListener(e -> showDatePicker());
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        if (value != null) {
            textField.setText(value.toString());
            try {
                selectedDate = LocalDate.parse(value.toString());
            } catch (DateTimeParseException e) {
                selectedDate = LocalDate.now();
            }
        } else {
            textField.setText("");
            selectedDate = LocalDate.now();
        }
        return panel;
    }

    @Override
    public String getCellEditorValue() {
        var text = textField.getText().trim();
        if (text.isEmpty()) {
            return null;
        }
        try {
            // 验证日期格式
            LocalDate.parse(text);
            return text;
        } catch (DateTimeParseException e) {
            // 如果输入的不是有效日期，返回原文本
            return text;
        }
    }

    private void showDatePicker() {
        // 创建日期选择对话框
        MyDatePicker datePicker = new MyDatePicker(selectedDate);
        datePicker.setDateSelectionListener(date -> {
            selectedDate = date;
            textField.setText(selectedDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        });
        // 显示对话框
        JOptionPane.showMessageDialog(panel, datePicker, "选择日期", JOptionPane.PLAIN_MESSAGE);
    }
}
