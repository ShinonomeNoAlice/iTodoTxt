package org.yhc.itodotxt.plugin;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowFactory;
import com.intellij.psi.search.FilenameIndex;
import com.intellij.psi.search.GlobalSearchScope;
import com.intellij.ui.content.ContentFactory;
import com.intellij.ui.content.ContentManager;
import org.jetbrains.annotations.NotNull;
import org.yhc.itodotxt.ui.TodoToolWindow;

import java.util.LinkedHashSet;

import static org.yhc.itodotxt.util.Constant.FILE_EXTENSION;
import static org.yhc.itodotxt.util.Constant.getDisplayName;

/**
 * @author Yahocen
 */
public class TodoToolWindowFactory implements ToolWindowFactory {

    @Override
    public void createToolWindowContent(@NotNull Project project, @NotNull ToolWindow toolWindow) {
        // 获取所有待办文件
        var scope = GlobalSearchScope.projectScope(project);
        var todoFiles = new LinkedHashSet<VirtualFile>();
        todoFiles.addAll(FilenameIndex.getVirtualFilesByName(FILE_EXTENSION, scope));
        todoFiles.addAll(FilenameIndex.getAllFilesByExt(project, FILE_EXTENSION, scope));
        // 为每个待办文件创建一个新的窗口
        for (VirtualFile todoFile : todoFiles) {
            createTodoToolWindow(todoFile, toolWindow.getContentManager());
        }
    }

    public static void createTodoToolWindow(@NotNull VirtualFile todoFile, @NotNull ContentManager contentManager) {
        // 内容工厂
        var contentFactory = ContentFactory.getInstance();
        // 创建待办窗口
        var displayName = getDisplayName(todoFile.getName());
        // 添加待办窗口
        var content = contentFactory.createContent(new TodoToolWindow(todoFile), displayName, false);
        contentManager.addContent(content);
    }

}
