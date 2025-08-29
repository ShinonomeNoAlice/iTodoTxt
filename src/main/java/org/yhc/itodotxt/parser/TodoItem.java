package org.yhc.itodotxt.parser;

import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.yhc.itodotxt.parser.TodoParser.serialize;

/**
 * @author Yahocen
 */
public class TodoItem {

    private boolean completed;
    private LocalDate completionDate;
    private String priority;  // 仅未完成任务的标准优先级，或完成任务的扩展优先级（pri:）
    private LocalDate creationDate;
    private String description;  // 去除元数据后的核心描述（项目/上下文已分离）
    private List<String> projects = new ArrayList<>();  // 任务所属项目（+project）
    private List<String> contexts = new ArrayList<>();  // 任务上下文（@context）
    private List<Metadata> metadata = new ArrayList<>();  // 扩展元数据（key:value）

    public TodoItem() {}

    public TodoItem(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDate getCompletionDate() {
        return completionDate;
    }

    public void setCompletionDate(LocalDate completionDate) {
        this.completionDate = completionDate;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDate getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDate creationDate) {
        this.creationDate = creationDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getProjects() {
        return projects;
    }

    public void setProjects(@NotNull List<String> projects) {
        this.projects = projects;
    }

    public List<String> getContexts() {
        return contexts;
    }

    public void setContexts(@NotNull List<String> contexts) {
        this.contexts = contexts;
    }

    public List<Metadata> getMetadata() {
        return metadata;
    }

    public void setMetadata(@NotNull List<Metadata> metadata) {
        this.metadata = metadata;
    }

    public void addProject(String project) {
        this.projects.add(project);
    }

    public void addContext(String context) {
        this.contexts.add(context);
    }

    public void addMetadata(String key, String value) {
        this.metadata.add(new Metadata(key, value));
    }

    public void addMetadata(Metadata metadata) {
        this.metadata.add(metadata);
    }

    @Override
    public String toString() {
        return serialize(this);
    }
}
