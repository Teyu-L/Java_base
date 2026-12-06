package ru.urfu.student.project.model;

public enum PublicationFrequency {
    MONTHLY("Ежемесячно"),
    QUARTERLY("Ежеквартально"),
    YEARLY("Ежегодно");

    private final String description;

    PublicationFrequency(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
