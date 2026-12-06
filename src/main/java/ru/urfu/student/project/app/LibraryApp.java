package ru.urfu.student.project.app;

import ru.urfu.student.project.exception.DocumentNotFoundException;
import ru.urfu.student.project.exception.InvalidLibraryStateException;
import ru.urfu.student.project.model.Book;
import ru.urfu.student.project.model.Genre;
import ru.urfu.student.project.model.LibraryItem;
import ru.urfu.student.project.model.LoanRecord;
import ru.urfu.student.project.model.Magazine;
import ru.urfu.student.project.model.PublicationFrequency;
import ru.urfu.student.project.service.LibraryService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    private final LibraryService service = new LibraryService();
    private final Scanner scanner = new Scanner(System.in);
    private final List<LoanRecord> loanHistory = new ArrayList<>();

    public static void main(String[] args) {
        new LibraryApp().run();
    }

    private void run() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> service.printAllItems();
                case "2" -> addBook();
                case "3" -> addMagazine();
                case "4" -> lendItem();
                case "5" -> returnItem();
                case "6" -> service.sortItems();
                case "7" -> service.countByGenre();
                case "8" -> showLoanHistory();
                case "0" -> {
                    System.out.println("Выход из программы.");
                    return;
                }
                default -> System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Система управления библиотекой ===");
        System.out.println("1. Показать все элементы");
        System.out.println("2. Добавить книгу");
        System.out.println("3. Добавить журнал");
        System.out.println("4. Выдать элемент");
        System.out.println("5. Вернуть элемент");
        System.out.println("6. Сортировать элементы по названию");
        System.out.println("7. Статистика по жанрам");
        System.out.println("8. История выдач");
        System.out.println("0. Выход");
        System.out.print("Выбор: ");
    }

    private void addBook() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Название: ");
        String title = scanner.nextLine();
        System.out.print("Автор: ");
        String author = scanner.nextLine();
        System.out.print("Год: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Жанр (FICTION, NON_FICTION, SCIENCE, HISTORY): ");
        Genre genre = Genre.valueOf(scanner.nextLine().toUpperCase());
        System.out.print("Количество страниц: ");
        int pages = Integer.parseInt(scanner.nextLine());

        Book book = new Book(id, title, author, year, genre, pages);
        service.addItem(book);
        System.out.println("Книга добавлена.");
    }

    private void addMagazine() {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("Название: ");
        String title = scanner.nextLine();
        System.out.print("Автор: ");
        String author = scanner.nextLine();
        System.out.print("Год: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Номер выпуска: ");
        int issue = Integer.parseInt(scanner.nextLine());
        System.out.print("Периодичность (MONTHLY, QUARTERLY, YEARLY): ");
        PublicationFrequency freq = PublicationFrequency.valueOf(scanner.nextLine().toUpperCase());

        Magazine mag = new Magazine(id, title, author, year, issue, freq);
        service.addItem(mag);
        System.out.println("Журнал добавлен.");
    }

    private void lendItem() {
        System.out.print("ID элемента для выдачи: ");
        String id = scanner.nextLine();
        try {
            service.lendItem(id);
            LibraryItem item = service.findById(id);
            loanHistory.add(new LoanRecord("Пользователь", LocalDate.now().toString()));
            System.out.println("Элемент '" + item.getTitle() + "' выдан.");
        } catch (DocumentNotFoundException | InvalidLibraryStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void returnItem() {
        System.out.print("ID элемента для возврата: ");
        String id = scanner.nextLine();
        try {
            service.returnItem(id);
            LibraryItem item = service.findById(id);
            System.out.println("Элемент '" + item.getTitle() + "' возвращен.");
        } catch (DocumentNotFoundException | InvalidLibraryStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void showLoanHistory() {
        if (loanHistory.isEmpty()) {
            System.out.println("История выдач пуста.");
            return;
        }
        System.out.println("История выдач (отсортировано по дате):");
        Collections.sort(loanHistory);
        for (LoanRecord record : loanHistory) {
            System.out.println("- " + record.borrowerName() + " на " + record.loanDate());
        }
    }
}
