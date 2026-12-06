package ru.urfu.student.project.model;

public enum DocumentStatus {
    DRAFT("Черновик", 1),
    REVIEW("На проверке", 2),
    PUBLISHED("Опубликован", 3),
    ARCHIVED("Архив", 4);

    private final String label;
    private final int priority;

    DocumentStatus(String label, int priority) {
        this.label = label;
        this.priority = priority;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }
}
