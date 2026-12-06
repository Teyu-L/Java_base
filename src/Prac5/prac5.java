package Prac5;

import java.util.Arrays;

public class Prac5 {
    // Программа использует иерархию документов из задания 2, обрабатывает массив
    // документов в едином цикле с полиморфным вызовом методов и вычислением общего
    // объема в байтах.

    public static abstract class Document implements Comparable<Document> {
        private String title;
        private String author;
        private String modificationDate;

        public Document(String title, String author, String modificationDate) {
            this.title = title;
            this.author = author;
            this.modificationDate = modificationDate;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public String getModificationDate() {
            return modificationDate;
        }

        public abstract String getDescription();

        public abstract int getSizeInBytes();

        @Override
        public int compareTo(Document other) {
            int sizeCompare = Integer.compare(this.getSizeInBytes(), other.getSizeInBytes());
            if (sizeCompare != 0) {
                return sizeCompare;
            }
            return this.title.compareTo(other.title);
        }

        @Override
        public String toString() {
            return "Document{title='" + title + "', author='" + author + "', date='" + modificationDate + "', size="
                    + getSizeInBytes() + " bytes}";
        }
    }

    public static class TextDocument extends Document {
        private int wordCount;

        public TextDocument(String title, String author, String modificationDate, int wordCount) {
            super(title, author, modificationDate);
            this.wordCount = wordCount;
        }

        @Override
        public String getDescription() {
            return "Text: " + getTitle() + " (" + wordCount + " words)";
        }

        @Override
        public int getSizeInBytes() {
            return wordCount * 6;
        }
    }

    public static class SpreadsheetDocument extends Document {
        private int rows;
        private int columns;

        public SpreadsheetDocument(String title, String author, String modificationDate, int rows, int columns) {
            super(title, author, modificationDate);
            this.rows = rows;
            this.columns = columns;
        }

        @Override
        public String getDescription() {
            return "Spreadsheet: " + getTitle() + " (" + rows + "x" + columns + ")";
        }

        @Override
        public int getSizeInBytes() {
            return rows * columns * 32;
        }
    }

    public static class PresentationDocument extends Document {
        private int slideCount;

        public PresentationDocument(String title, String author, String modificationDate, int slideCount) {
            super(title, author, modificationDate);
            this.slideCount = slideCount;
        }

        @Override
        public String getDescription() {
            return "Presentation: " + getTitle() + " (" + slideCount + " slides)";
        }

        @Override
        public int getSizeInBytes() {
            return slideCount * 102400;
        }
    }

    public static void main(String[] args) {
        Document[] docs = {
                new TextDocument("Report 1", "Alice", "2026-12-01", 1000),
                new TextDocument("Notes", "Alice", "2026-12-02", 500),
                new SpreadsheetDocument("Sales", "Bob", "2026-12-03", 50, 5),
                new SpreadsheetDocument("Budget", "Bob", "2026-12-04", 200, 10),
                new PresentationDocument("Lecture", "Charlie", "2026-12-05", 20),
                new PresentationDocument("Pitch", "Charlie", "2026-12-06", 10)
        };

        long totalSize = 0;
        System.out.println("=== Processing Document Array ===");
        for (Document doc : docs) {
            System.out.println(doc.getDescription());
            System.out.println("ToString: " + doc);
            totalSize += doc.getSizeInBytes();
            System.out.println("-------------------");
        }

        System.out.println("Total storage size of all documents: " + totalSize + " bytes");
        System.out.println("Formula: TotalSize = SUM(getSizeInBytes() for each document in array)");

        Arrays.sort(docs);
        System.out.println("\n=== Sorted Documents (by size ascending) ===");
        for (Document doc : docs) {
            System.out.println(doc.getDescription() + " -> " + doc.getSizeInBytes() + " bytes");
        }
    }
}
