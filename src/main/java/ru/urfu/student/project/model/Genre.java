package ru.urfu.student.project.model;

public enum Genre {
    FICTION("Художественная литература"),
    NON_FICTION("Научно-популярная литература"),
    SCIENCE("Научная литература"),
    HISTORY("Историческая литература");

    private final String description;

    Genre(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
