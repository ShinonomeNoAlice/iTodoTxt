package org.yhc.itodotxt.util;

import com.intellij.ui.JBColor;
import com.intellij.ui.components.JBLabel;
import com.intellij.ui.components.JBPanel;
import org.jetbrains.annotations.NotNull;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.function.Consumer;

/**
 * @author Yahocen
 */
public class MyDatePicker extends JBPanel<MyDatePicker> {

    private LocalDate selectedDate;
    private Consumer<LocalDate> dateSelectionListener;
    private JPanel calendarPanel;
    private JBLabel monthLabel;

    public MyDatePicker() {
        super(new BorderLayout());
        this.selectedDate = LocalDate.now();
        initializeComponents();
    }

    public MyDatePicker(LocalDate initialDate) {
        super(new BorderLayout());
        this.selectedDate = initialDate != null ? initialDate : LocalDate.now();
        initializeComponents();
    }

    private void initializeComponents() {
        // 创建日历面板
        calendarPanel = new JPanel(new GridLayout(7, 7));

        // 星期标题
        String[] weekdays = {"日", "一", "二", "三", "四", "五", "六"};
        for (String weekday : weekdays) {
            JLabel label = new JLabel(weekday, SwingConstants.CENTER);
            label.setFont(label.getFont().deriveFont(Font.BOLD));
            calendarPanel.add(label);
        }

        // 顶部控制面板（月份选择）
        JPanel topPanel = new JPanel(new FlowLayout());
        JButton prevMonthButton = new JButton("<");
        JButton nextMonthButton = new JButton(">");
        monthLabel = new JBLabel(selectedDate.format(DateTimeFormatter.ofPattern("yyyy年MM月")));

        prevMonthButton.addActionListener(e -> {
            selectedDate = selectedDate.minusMonths(1);
            updateCalendar();
        });

        nextMonthButton.addActionListener(e -> {
            selectedDate = selectedDate.plusMonths(1);
            updateCalendar();
        });

        topPanel.add(prevMonthButton);
        topPanel.add(monthLabel);
        topPanel.add(nextMonthButton);

        add(topPanel, BorderLayout.NORTH);
        add(calendarPanel, BorderLayout.CENTER);

        updateCalendar();
    }

    private void updateCalendar() {
        // 更新月份标签
        monthLabel.setText(selectedDate.format(DateTimeFormatter.ofPattern("yyyy年MM月")));

        // 清除旧的日期按钮（保留星期标题）
        Component[] components = calendarPanel.getComponents();
        for (int i = 7; i < components.length; i++) {
            calendarPanel.remove(7);
        }

        // 重新绘制日历
        LocalDate firstDayOfMonth = selectedDate.withDayOfMonth(1);
        int daysInMonth = selectedDate.lengthOfMonth();
        int firstDayOfWeek = firstDayOfMonth.getDayOfWeek().getValue() % 7;

        // 填充月初的空位
        for (int i = components.length; i < firstDayOfWeek + 7; i++) {
            calendarPanel.add(new JLabel(""));
        }

        // 添加日期按钮
        for (int day = 1; day <= daysInMonth; day++) {
            JButton dayButton = getJButton(day);
            calendarPanel.add(dayButton);
        }

        calendarPanel.revalidate();
        calendarPanel.repaint();
    }

    private @NotNull JButton getJButton(int day) {
        JButton dayButton = new JButton(String.valueOf(day));
        LocalDate buttonDate = LocalDate.of(selectedDate.getYear(), selectedDate.getMonth(), day);
        if (buttonDate.equals(selectedDate)) {
            dayButton.setBackground(JBColor.LIGHT_GRAY);
        }

        dayButton.addActionListener(e -> {
            selectedDate = buttonDate;
            if (dateSelectionListener != null) {
                dateSelectionListener.accept(selectedDate);
            }
        });
        return dayButton;
    }

    public LocalDate getSelectedDate() {
        return selectedDate;
    }

    public void setDateSelectionListener(Consumer<LocalDate> listener) {
        this.dateSelectionListener = listener;
    }

}
