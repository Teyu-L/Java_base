package Prac4;

import java.util.Objects;

public class prac4_2 {
    // Программа моделирует иерархию документов с базовым классом Document и наследниками TextDocument, SpreadsheetDocument, PresentationDocument, демонстрируя полиморфизм, инкапсуляцию и переопределение методов описания и размера.

    public static abstract class Document {
        private String title;
        private String author;
        private String modificationDate;

        public Document(String title, String author, String modificationDate) {
            this.title = title;
            this.author = author;
            this.modificationDate = modificationDate;
        }

        public String getTitle() { return title; }
        public String getAuthor() { return author; }
        public String getModificationDate() { return modificationDate; }

        public abstract String getDescription();
        public abstract int getSizeInBytes();

        public String getSizeDescription() {
            return "Size: " + getSizeInBytes() + " bytes";
        }

        @Override
        public String toString() {
            return "Document{title='" + title + "', author='" + author + "', date='" + modificationDate + "'}";
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Document document = (Document) o;
            return Objects.equals(title, document.title) && Objects.equals(author, document.author) && Objects.equals(modificationDate, document.modificationDate);
        }

        @Override
        public int hashCode() {
            return Objects.hash(title, author, modificationDate);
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
            return "Text Document: " + getTitle() + " by " + getAuthor() + ", words: " + wordCount;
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
            return "Spreadsheet Document: " + getTitle() + ", grid: " + rows + "x" + columns;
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
            return "Presentation Document: " + getTitle() + ", slides: " + slideCount;
        }

        @Override
        public int getSizeInBytes() {
            return slideCount * 102400;
        }
    }

    public static void main(String[] args) {
        Document[] docs = {
            new TextDocument("Report", "Alice", "2026-12-06", 1500),
            new SpreadsheetDocument("Budget", "Bob", "2026-12-05", 100, 10),
            new PresentationDocument("Pitch", "Charlie", "2026-12-04", 15)
        };

        for (Document d : docs) {
            System.out.println(d.getDescription());
            System.out.println(d.getSizeDescription());
            System.out.println(d);
            System.out.println("---");
        }
    }
}
