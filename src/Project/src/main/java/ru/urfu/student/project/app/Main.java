package ru.urfu.student.project.app;

import ru.urfu.student.project.exception.DocumentStorageException;
import ru.urfu.student.project.exception.InvalidDocumentStateException;
import ru.urfu.student.project.model.Document;
import ru.urfu.student.project.model.DocumentMetadata;
import ru.urfu.student.project.model.DocumentStatus;
import ru.urfu.student.project.model.PresentationDocument;
import ru.urfu.student.project.model.SpreadsheetDocument;
import ru.urfu.student.project.model.TextDocument;
import ru.urfu.student.project.service.DocumentService;

import java.util.List;

public class Main {
    private static final String STORAGE_PATH = "data/documents.json";

    public static void main(String[] args) {
        DocumentService service = new DocumentService(STORAGE_PATH);

        // 1. Чтение при запуске (проверяемое исключение DocumentStorageException)
        try {
            service.load();
            if (service.getAll().isEmpty()) {
                System.out.println("Хранилище пусто. Инициализация начальных документов...");
                service.addDocument(new TextDocument("Report 1", new DocumentMetadata("Alice", "2026-12-01"),
                        DocumentStatus.PUBLISHED, 1000));
                service.addDocument(new TextDocument("Notes", new DocumentMetadata("Alice", "2026-12-02"),
                        DocumentStatus.DRAFT, 500));
                service.addDocument(new SpreadsheetDocument("Sales", new DocumentMetadata("Bob", "2026-12-03"),
                        DocumentStatus.REVIEW, 50, 5));
                service.addDocument(new SpreadsheetDocument("Budget", new DocumentMetadata("Bob", "2026-12-04"),
                        DocumentStatus.ARCHIVED, 200, 10));
                service.addDocument(new PresentationDocument("Lecture", new DocumentMetadata("Charlie", "2026-12-05"),
                        DocumentStatus.PUBLISHED, 20));
            } else {
                System.out.println("Документы успешно восстановлены из " + STORAGE_PATH + " ("
                        + service.getAll().size() + " шт.)");
            }
        } catch (DocumentStorageException e) {
            System.err.println("Ошибка работы с хранилищем: " + e.getMessage());
            return;
        }

        // 2. Обычный сценарий работы
        System.out.println("\n=== Все документы ===");
        for (Document doc : service.getAll()) {
            System.out.println(doc.getDescription() + " [" + doc.getStatus().getLabel() + "]");
            System.out.println("  Подсказка: " + doc.getWorkflowHint());
        }
        System.out.println("Общий объём: " + service.getTotalSize() + " байт");

        System.out.println("\n=== Сортировка по размеру ===");
        List<Document> sorted = service.getSortedBySize();
        for (Document doc : sorted) {
            System.out.println(doc.getDescription() + " -> " + doc.getSizeInBytes() + " байт");
        }

        // 3. Демонстрация стандартных исключений
        System.out.println("\n=== Демонстрация исключений ===");
        try {
            new TextDocument("Broken", new DocumentMetadata("Alice", "2026-12-06"), DocumentStatus.DRAFT, -10);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймано IllegalArgumentException: " + e.getMessage());
        }

        try {
            service.getDocument(999);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Поймано IndexOutOfBoundsException: " + e.getMessage());
        }

        // 4. Демонстрация собственного непроверяемого исключения (InvalidDocumentStateException)
        try {
            service.updateStatus(3, DocumentStatus.DRAFT); // Budget имеет статус ARCHIVED
        } catch (InvalidDocumentStateException e) {
            System.out.println("Поймано InvalidDocumentStateException: " + e.getMessage());
        } catch (DocumentStorageException e) {
            System.out.println("Поймано DocumentStorageException: " + e.getMessage());
        }

        // 5. Демонстрация собственного проверяемого исключения (DocumentStorageException)
        DocumentService brokenService = new DocumentService("");
        try {
            brokenService.save();
        } catch (DocumentStorageException e) {
            System.out.println("Поймано DocumentStorageException: " + e.getMessage());
        }
    }
}
