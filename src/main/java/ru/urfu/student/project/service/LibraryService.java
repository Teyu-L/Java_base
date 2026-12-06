package ru.urfu.student.project.service;

import ru.urfu.student.project.exception.DocumentNotFoundException;
import ru.urfu.student.project.exception.InvalidLibraryStateException;
import ru.urfu.student.project.model.Book;
import ru.urfu.student.project.model.Genre;
import ru.urfu.student.project.model.LibraryItem;
import ru.urfu.student.project.model.Lendable;
import ru.urfu.student.project.model.Magazine;
import ru.urfu.student.project.model.PublicationFrequency;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LibraryService {
    private static final String DATA_FILE = "library_data.txt";
    private final List<LibraryItem> items = new ArrayList<>();

    public LibraryService() {
        load();
    }

    public void addItem(LibraryItem item) {
        items.add(item);
        save();
    }

    public LibraryItem findById(String id) throws DocumentNotFoundException {
        for (LibraryItem item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        throw new DocumentNotFoundException("Элемент с id '" + id + "' не найден в библиотеке.");
    }

    public void lendItem(String id) throws DocumentNotFoundException {
        LibraryItem item = findById(id);
        if (!(item instanceof Lendable)) {
            throw new InvalidLibraryStateException("Элемент '" + item.getTitle() + "' не поддерживает выдачу.");
        }
        ((Lendable) item).lend();
        save();
    }

    public void returnItem(String id) throws DocumentNotFoundException {
        LibraryItem item = findById(id);
        if (!(item instanceof Lendable)) {
            throw new InvalidLibraryStateException("Элемент '" + item.getTitle() + "' не поддерживает возврат.");
        }
        ((Lendable) item).returnItem();
        save();
    }

    public void sortItems() {
        Collections.sort(items);
        save();
    }

    public List<LibraryItem> getAllItems() {
        return new ArrayList<>(items);
    }

    public void printAllItems() {
        if (items.isEmpty()) {
            System.out.println("Библиотека пуста.");
            return;
        }
        for (LibraryItem item : items) {
            String status = (item instanceof Lendable l) ? (l.isAvailable() ? "доступен" : "выдан") : "N/A";
            System.out.println("- " + item.getDescription() + " | Статус: " + status);
        }
    }

    public void countByGenre() {
        int fiction = 0, nonFiction = 0, science = 0, history = 0;
        for (LibraryItem item : items) {
            if (item instanceof Book b) {
                switch (b.getGenre()) {
                    case FICTION -> fiction++;
                    case NON_FICTION -> nonFiction++;
                    case SCIENCE -> science++;
                    case HISTORY -> history++;
                }
            }
        }
        System.out.println("Распределение книг по жанрам:");
        System.out.println("Художественная литература: " + fiction);
        System.out.println("Научно-популярная литература: " + nonFiction);
        System.out.println("Научная литература: " + science);
        System.out.println("Историческая литература: " + history);
    }

    private void load() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            items.add(new Book("B001", "Война и мир", "Л. Н. Толстой", 1869, Genre.FICTION, 1225));
            items.add(new Book("B002", "Краткая история времени", "Стивен Хокинг", 1988, Genre.SCIENCE, 256));
            items.add(new Magazine("M001", "Наука и жизнь", "Редакция журнала", 2024, 5, PublicationFrequency.MONTHLY));
            items.add(new Magazine("M002", "Вокруг света", "Редакция журнала", 2024, 3, PublicationFrequency.MONTHLY));
            save();
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                if (line.startsWith("book|")) {
                    items.add((LibraryItem) new Book("", "", "", 0, Genre.FICTION, 0).fromStorageString(line));
                } else if (line.startsWith("magazine|")) {
                    items.add((LibraryItem) new Magazine("", "", "", 0, 0, PublicationFrequency.MONTHLY).fromStorageString(line));
                }
            }
        } catch (IOException e) {
            System.err.println("Ошибка загрузки данных: " + e.getMessage());
        }
    }

    private void save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (LibraryItem item : items) {
                writer.write(item.toStorageString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка сохранения данных: " + e.getMessage());
        }
    }
}
