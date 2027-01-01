package org.yhc.itodotxt.util;

/**
 * @author Yahocen
 */
public class Constant {

    public static final String FILE_EXTENSION = "todo.txt";

    public static final String FILE_EXTENSION_FULL = ".todo.txt";

    public static final String PLUGIN_ID = "ITodoTxt";

    public static boolean isTodoTxtFileName(String fileName) {
        return fileName != null && (FILE_EXTENSION.equals(fileName) || fileName.endsWith(FILE_EXTENSION_FULL));
    }

    public static String getDisplayName(String fileName) {
        if (FILE_EXTENSION.equals(fileName)) {
            return fileName;
        }
        return fileName.endsWith(FILE_EXTENSION_FULL)
                ? fileName.substring(0, fileName.length() - FILE_EXTENSION_FULL.length())
                : fileName;
    }

}
