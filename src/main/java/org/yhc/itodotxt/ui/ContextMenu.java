package org.yhc.itodotxt.ui;

import com.intellij.openapi.ui.JBPopupMenu;

import javax.swing.*;
import javax.swing.event.PopupMenuEvent;
import javax.swing.event.PopupMenuListener;

import static org.yhc.itodotxt.util.TodoTxtBundle.message;

/**
 * @author Yahocen
 */
public class ContextMenu extends JBPopupMenu {

    private final TodoToolWindow parentWindow;
    private final JMenuItem addItem;
    private final JMenuItem deleteItem;
    private final JMenuItem completeItem;

    public ContextMenu(TodoToolWindow parentWindow) {
        this.parentWindow = parentWindow;
        addItem = new JMenuItem(message("action.add.task"));
        deleteItem = new JMenuItem(message("action.delete.task"));
        completeItem = new JMenuItem(message("table.contextmenu.complete"));

        this.add(addItem);
        this.add(deleteItem);
        this.addSeparator();
        this.add(completeItem);

        // 添加监听器来监听菜单显示事件
        this.addPopupMenuListener(new PopupMenuListener() {
            @Override
            public void popupMenuWillBecomeVisible(PopupMenuEvent e) {
                // 菜单即将显示时的处理逻辑
                onMenuWillShow();
            }

            @Override
            public void popupMenuWillBecomeInvisible(PopupMenuEvent e) {
                // 菜单即将隐藏时的处理逻辑
            }

            @Override
            public void popupMenuCanceled(PopupMenuEvent e) {
                // 菜单被取消时的处理逻辑
            }
        });

        setupEventHandlers();
        // 初始化时设置菜单项可见性
        initializeMenuItemsVisibility();
    }

    private void initializeMenuItemsVisibility() {
        // "添加"项始终可见
        addItem.setVisible(true);
        // 初始状态下其他项不可见
        deleteItem.setEnabled(false);
        completeItem.setEnabled(false);
    }

    private void setupEventHandlers() {
        addItem.addActionListener(e -> parentWindow.addTodoItem());
        deleteItem.addActionListener(e -> parentWindow.deleteTodoItem());
        completeItem.addActionListener(e -> parentWindow.completeTodoItem());
    }

    /**
     * 当菜单即将显示时调用此方法
     */
    private void onMenuWillShow() {
        // "添加"项始终可用
        addItem.setEnabled(true);
        // 根据是否选中了待办事项来决定其他项的可见性
        parentWindow.getTodoTable().getSelectedTodoItem().ifPresentOrElse(todoItem -> {
            completeItem.setText(todoItem.isCompleted() ? message("table.contextmenu.uncomplete") : message("table.contextmenu.complete"));
            deleteItem.setEnabled(true);
            completeItem.setEnabled(true);
        }, () -> {
            deleteItem.setEnabled(false);
            completeItem.setEnabled(false);
        });
    }

}
