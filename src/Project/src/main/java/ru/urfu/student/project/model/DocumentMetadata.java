package ru.urfu.student.project.model;

import java.util.Objects;

public record DocumentMetadata(String author, String modificationDate) implements Comparable<DocumentMetadata> {
    public DocumentMetadata {
        Objects.requireNonNull(author, "Автор не может быть null");
        Objects.requireNonNull(modificationDate, "Дата изменения не может быть null");
        if (author.isBlank()) {
            throw new IllegalArgumentException("Имя автора не может быть пустым");
        }
    }

    @Override
    public int compareTo(DocumentMetadata other) {
        int dateCompare = this.modificationDate.compareTo(other.modificationDate);
        if (dateCompare != 0) {
            return dateCompare;
        }
        return this.author.compareTo(other.author);
    }
}
