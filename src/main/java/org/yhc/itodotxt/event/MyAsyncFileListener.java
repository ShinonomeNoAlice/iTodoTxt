package org.yhc.itodotxt.event;

import com.intellij.openapi.vfs.AsyncFileListener;
import com.intellij.openapi.vfs.newvfs.events.VFileCreateEvent;
import com.intellij.openapi.vfs.newvfs.events.VFileDeleteEvent;
import com.intellij.openapi.vfs.newvfs.events.VFileEvent;
import com.intellij.psi.PsiManager;
import com.intellij.ui.content.Content;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.yhc.itodotxt.util.Constant;
import org.yhc.itodotxt.util.VFileUtil;

import java.util.List;

import static org.yhc.itodotxt.plugin.TodoToolWindowFactory.createTodoToolWindow;
import static org.yhc.itodotxt.util.Constant.isTodoTxtFileName;

/**
 * @author Yahocen
 */
public class MyAsyncFileListener implements AsyncFileListener {

    @Override
    public @Nullable ChangeApplier prepareChange(@NotNull List<? extends @NotNull VFileEvent> events) {
        if(events.getFirst().getRequestor() instanceof PsiManager) {
            if(events.getFirst() instanceof VFileCreateEvent) {
                return new AsyncFileListener.ChangeApplier(){
                    @Override
                    @SuppressWarnings("unchecked")
                    public void afterVfsChange() {
                        addTodoToolWindow((List<VFileCreateEvent>) events);
                    }
                };
            }
            if(events.getFirst() instanceof VFileDeleteEvent) {
                return new AsyncFileListener.ChangeApplier(){
                    @Override
                    @SuppressWarnings("unchecked")
                    public void afterVfsChange() {
                        removeTodoToolWindow((List<VFileDeleteEvent>) events);
                    }
                };
            }
        }
        return null;
    }

    private void addTodoToolWindow(List<VFileCreateEvent> events) {
        var project = ((PsiManager) events.getFirst().getRequestor()).getProject();
        VFileUtil.findToolWindow(project).ifPresent(toolWindow -> {
            var contentManager = toolWindow.getContentManager();
            for (VFileEvent event : events) {
                var path = event.getPath();
                var fileName = path.substring(path.lastIndexOf("/") + 1);
                if (isTodoTxtFileName(fileName)) {
                    VFileUtil.findVirtualFile(path).ifPresent(virtualFile -> {
                        createTodoToolWindow(virtualFile, contentManager);
                    });
                }
            }
        });
    }

    private void removeTodoToolWindow(List<VFileDeleteEvent> events) {
        var project = ((PsiManager) events.getFirst().getRequestor()).getProject();
        VFileUtil.findToolWindow(project).ifPresent(toolWindow -> {
            var contentManager = toolWindow.getContentManager();
            var delFileNames = events.stream()
                    .map(e -> e.getPath().substring(e.getPath().lastIndexOf("/") + 1))
                    .filter(Constant::isTodoTxtFileName)
                    .map(Constant::getDisplayName)
                    .toList();
            for (Content content : contentManager.getContents()) {
                if(delFileNames.contains(content.getToolwindowTitle())) {
                    contentManager.removeContent(content, true);
                }
            }
        });
    }

}
