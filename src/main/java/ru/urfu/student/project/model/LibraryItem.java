package ru.urfu.student.project.model;

import java.util.Objects;

public abstract class LibraryItem implements Comparable<LibraryItem> {
    private final String id;
    private final String title;
    private final String author;
    private final int year;

    public LibraryItem(String id, String title, String author, int year) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }

    public abstract String getDescription();
    public abstract String toStorageString();
    public abstract LibraryItem fromStorageString(String data);

    @Override
    public int compareTo(LibraryItem other) {
        return this.title.compareToIgnoreCase(other.title);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LibraryItem)) return false;
        LibraryItem that = (LibraryItem) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "', title='" + title + "', author='" + author + "', year=" + year + "}";
    }
}
