package org.yhc.itodotxt.ui;

import com.intellij.ui.components.JBLabel;
import org.yhc.itodotxt.parser.TodoItem;

import java.time.LocalDate;
import java.util.List;

import static org.yhc.itodotxt.util.TodoTxtBundle.message;

/**
 * @author Yahocen
 */
public class StatusLabel extends JBLabel {

    public StatusLabel() {

    }

    // 根据需求文档增强统计信息显示
    public void updateStatus(List<TodoItem> todoItems) {
        long completedCount = todoItems.stream().filter(TodoItem::isCompleted).count();
        long totalCount = todoItems.size();
        long uncompletedCount = totalCount - completedCount;
        
        // 计算今日完成数
        long todayCompletedCount = todoItems.stream()
                .filter(TodoItem::isCompleted)
                .filter(item -> {
                    LocalDate completionDate = item.getCompletionDate();
                    return completionDate != null && completionDate.equals(LocalDate.now());
                })
                .count();
        
        // 计算本周完成数
        LocalDate today = LocalDate.now();
        LocalDate startOfWeek = today.minusDays(today.getDayOfWeek().getValue() - 1);
        LocalDate endOfWeek = startOfWeek.plusDays(6);
        
        long weekCompletedCount = todoItems.stream()
                .filter(TodoItem::isCompleted)
                .filter(item -> {
                    LocalDate completionDate = item.getCompletionDate();
                    return completionDate != null && 
                           !completionDate.isBefore(startOfWeek) && 
                           !completionDate.isAfter(endOfWeek);
                })
                .count();
        
        // 计算完成率
        double completionRate = totalCount > 0 ? (double) completedCount / totalCount * 100 : 0;

        String text = String.format("%s: %d, %s: %d, %s: %d, %s: %d, %s: %d, %s: %.1f%%",
                message("status.total"), totalCount,
                message("status.pending"), uncompletedCount,
                message("status.completed"), completedCount,
                message("status.today"), todayCompletedCount,
                message("status.this.week"), weekCompletedCount,
                message("status.completion.rate"), completionRate);
        this.setText(text);
    }

}