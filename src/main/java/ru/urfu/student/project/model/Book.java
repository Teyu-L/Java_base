package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.InvalidLibraryStateException;

public class Book extends LibraryItem implements Lendable {
    private final Genre genre;
    private final int pages;
    private boolean available;

    public Book(String id, String title, String author, int year, Genre genre, int pages) {
        super(id, title, author, year);
        this.genre = genre;
        this.pages = pages;
        this.available = true;
    }

    public Book(String id, String title, String author, int year, Genre genre, int pages, boolean available) {
        super(id, title, author, year);
        this.genre = genre;
        this.pages = pages;
        this.available = available;
    }

    public Genre getGenre() { return genre; }
    public int getPages() { return pages; }
    public boolean isAvailable() { return available; }

    @Override
    public void lend() {
        if (!available) {
            throw new InvalidLibraryStateException("Книга '" + getTitle() + "' уже выдана.");
        }
        available = false;
    }

    @Override
    public void returnItem() {
        available = true;
    }

    @Override
    public String getDescription() {
        return "Книга: " + getTitle() + " (" + getAuthor() + ", " + getYear() + "), жанр: " + genre.getDescription() + ", страниц: " + pages;
    }

    @Override
    public String toStorageString() {
        return "book|" + getId() + "|" + getTitle() + "|" + getAuthor() + "|" + getYear() + "|" + genre + "|" + pages + "|" + available;
    }

    @Override
    public LibraryItem fromStorageString(String data) {
        String[] parts = data.split("\\|");
        return new Book(parts[1], parts[2], parts[3], Integer.parseInt(parts[4]),
            Genre.valueOf(parts[5]), Integer.parseInt(parts[6]), Boolean.parseBoolean(parts[7]));
    }
}
