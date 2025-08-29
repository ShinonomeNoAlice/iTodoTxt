package org.yhc.itodotxt.plugin;

import com.intellij.openapi.fileTypes.LanguageFileType;
import com.intellij.openapi.fileTypes.PlainTextLanguage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

import static org.yhc.itodotxt.plugin.TodoIcons.FILE;
import static org.yhc.itodotxt.util.Constant.FILE_EXTENSION;

/**
 * @author Yahocen
 */
public class TodoTxtFileType extends LanguageFileType {

    // 不要删除，否则会报找不到文件类型的错误，注册在plugin.xml中
    public static final TodoTxtFileType INSTANCE = new TodoTxtFileType();

    private TodoTxtFileType() {
        super(PlainTextLanguage.INSTANCE);
    }

    @Override
    public @NotNull String getName() {
        return "TODO_TEXT";
    }

    @Override
    public @NotNull String getDescription() {
        // 添加文件描述
        return "TODO TXT";
    }

    @Override
    public @NotNull String getDefaultExtension() {
        return FILE_EXTENSION;
    }

    @Override
    public @Nullable Icon getIcon() {
        // 添加图标
        return FILE;
    }

}