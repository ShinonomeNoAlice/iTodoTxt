package org.yhc.itodotxt.parser;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author Yahocen
 */
public class TodoParser {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static TodoItem parse(String line) {
        if(null == line || line.trim().isEmpty()) {
            return new TodoItem();
        }
        String[] tokens = line.trim().split("\\s+");
        TodoItem item = new TodoItem();
        int i = 0;
        // ===== 1. 解析是否已完成任务 =====
        if (i < tokens.length && tokens[i].equals("x")) {
            item.setCompleted(true);
            i++;
            // ===== 2. 解析完成日期（x 后的第一个 token，尝试解析为日期）=====
            i = parseDate(tokens, i, item, true);
        } else {
            // ===== 未完成任务 =====
            // ===== 1. 解析优先级 (A)（仅在行首，且格式必须为 (A)，A 为大写字母，长度严格为 3，如 "(A)"）=====
            if (i < tokens.length && tokens[i].startsWith("(") && tokens[i].endsWith(")") && tokens[i].length() == 3) {
                String inner = tokens[i].substring(1, 2); // 取括号内的第一个字符
                if (inner.matches("[A-Z]")) { // 必须是一个大写字母
                    item.setPriority(inner);
                    i++;
                }
            }
        }
        // ===== 3. 解析创建日期（可能是完成日期后的下一个 token，尝试解析）=====
        i = parseDate(tokens, i, item, false);
        // ===== 4. 剩余部分作为描述（含项目、上下文、元数据）=====
        StringBuilder descBuilder = new StringBuilder();
        while (i < tokens.length) {
            descBuilder.append(tokens[i]).append(" ");
            i++;
        }
        String descriptionWithMeta = descBuilder.toString().trim();
        item.setDescription(descriptionWithMeta);
        // ===== 5. 解析项目 +xxx、上下文 @xxx、元数据 key:value =====
        parseDescription(item);
        return item;
    }

    /**
     * 解析日期的通用方法
     * @param tokens 分词后的字符串数组
     * @param index 当前处理的位置
     * @param item TodoItem对象
     * @param isCompletionDate 是否是完成日期
     * @return 处理后的索引位置
     */
    private static int parseDate(String[] tokens, int index, TodoItem item, boolean isCompletionDate) {
        if (index < tokens.length) {
            try {
                LocalDate date = LocalDate.parse(tokens[index], DATE_FORMATTER);
                if (isCompletionDate) {
                    item.setCompletionDate(date);
                } else {
                    item.setCreationDate(date);
                }
                index++;
            } catch (DateTimeParseException e) {
                // 日期解析失败，忽略，保持默认null
            }
        }
        return index;
    }

    private static void parseDescription(TodoItem item) {
        String description = item.getDescription();
        if (description == null || description.isEmpty()) {
            return;
        }
        String[] words = description.split("\\s+");
        StringBuilder cleanDescription = new StringBuilder();
        for (String word : words) {
            if (word.startsWith("+") && word.length() > 1) {
                // Project - must have content after +
                item.getProjects().add(word.substring(1));
            } else if (word.startsWith("@") && word.length() > 1) {
                // Context - must have content after @
                item.getContexts().add(word.substring(1));
            } else if (word.startsWith("pri:") && word.length() > 4 && item.isCompleted()) {
                // Priority metadata for completed tasks
                item.setPriority(word.substring(4));
            } else if (word.contains(":") && word.indexOf(':') > 0 && word.indexOf(':') < word.length() - 1) {
                // Metadata - must have content before and after :
                String[] parts = word.split(":", 2);
                if (parts.length == 2 && !parts[0].isEmpty() && !parts[1].isEmpty() &&
                        !parts[0].contains(" ") && !parts[1].contains(" ")) {
                    // Additional validation: key and value should not contain spaces
                    item.getMetadata().add(new Metadata(parts[0], parts[1]));
                } else {
                    appendWord(cleanDescription, word);
                }
            } else {
                appendWord(cleanDescription, word);
            }
        }
        // Clean up description (remove trailing space)
        item.setDescription(cleanDescription.toString().trim());
    }

    private static void appendWord(StringBuilder builder, String word) {
        if (!builder.isEmpty()) {
            builder.append(" ");
        }
        builder.append(word);
    }

    public static String serialize(TodoItem item) {
        List<String> parts = new ArrayList<>();
        // 已完成任务标记和完成日期
        if (item.isCompleted()) {
            parts.add("x");
            if (item.getCompletionDate() != null) {
                parts.add(item.getCompletionDate().format(DATE_FORMATTER));
            }
        } else {
            // 未完成任务优先级
            if (item.getPriority() != null) {
                parts.add("(" + item.getPriority() + ")");
            }
        }
        // 创建日期
        if (item.getCreationDate() != null) {
            parts.add(item.getCreationDate().format(DATE_FORMATTER));
        }
        // 核心描述
        if (item.getDescription() != null) {
            parts.add(item.getDescription());
        }
        // 项目
        item.getProjects().forEach(project -> parts.add("+" + project));
        // 上下文
        item.getContexts().forEach(context -> parts.add("@" + context));
        // 元数据（含完成任务的 pri:）
        item.getMetadata().forEach(meta -> parts.add(meta.getKey() + ":" + meta.getValue()));
        if (item.isCompleted() && item.getPriority() != null) {
            parts.add("pri:" + item.getPriority());
        }
        return String.join(" ", parts).trim();
    }

    public static void main(String[] args) {
        TodoItem completeItem = new TodoItem();
        completeItem.setCompleted(false);
        completeItem.setCompletionDate(LocalDate.of(2025, 8, 29));
        completeItem.setPriority("A");
        completeItem.setCreationDate(LocalDate.of(2025, 8, 28));
        completeItem.setDescription("this is task");
        completeItem.addProject("p1");
        completeItem.addContext("hj1");
        completeItem.addMetadata("key1", "val1");

        String todoTxt = serialize(completeItem);
        System.out.println(todoTxt);

        TodoItem item = parse(todoTxt);
        System.out.println(item);
    }

}
