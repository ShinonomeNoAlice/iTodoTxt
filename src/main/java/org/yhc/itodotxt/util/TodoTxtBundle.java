package org.yhc.itodotxt.util;

import com.intellij.AbstractBundle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.PropertyKey;

/**
 * @author Yahocen
 */
public class TodoTxtBundle extends AbstractBundle {

    public static final String BUNDLE = "messages.TodoTxtBundle";
    private static final TodoTxtBundle INSTANCE = new TodoTxtBundle();

    private TodoTxtBundle() {
        super(BUNDLE);
    }

    @NotNull
    public static String message(@NotNull @PropertyKey(resourceBundle = BUNDLE) String key, Object... params) {
        return INSTANCE.getMessage(key, params);
    }

}