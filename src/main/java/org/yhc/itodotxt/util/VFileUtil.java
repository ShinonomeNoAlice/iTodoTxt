package org.yhc.itodotxt.util;

import com.intellij.openapi.project.Project;
import com.intellij.openapi.project.ProjectLocator;
import com.intellij.openapi.vfs.LocalFileSystem;
import com.intellij.openapi.vfs.VirtualFile;
import com.intellij.openapi.wm.ToolWindow;
import com.intellij.openapi.wm.ToolWindowManager;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

import static org.yhc.itodotxt.util.Constant.PLUGIN_ID;

/**
 * @author Yahocen
 */
public class VFileUtil {

    public static Optional<VirtualFile> findVirtualFile(String path) {
        return Optional.ofNullable(LocalFileSystem.getInstance().findFileByPath(path));
    }

    public static Optional<Project> findProject(VirtualFile virtualFile) {
        if (virtualFile == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(ProjectLocator.getInstance().guessProjectForFile(virtualFile));
    }

    public static Optional<ToolWindow> findToolWindow(Project project) {
        if (project == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(ToolWindowManager.getInstance(project).getToolWindow(PLUGIN_ID));
    }

}
