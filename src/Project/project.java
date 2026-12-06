package Project;

import java.util.Arrays;

public class Project {

    public enum DocumentStatus {
        DRAFT("Черновик", 1),
        REVIEW("На проверке", 2),
        PUBLISHED("Опубликован", 3),
        ARCHIVED("Архив", 4);

        private final String label;
        private final int priority;

        DocumentStatus(String label, int priority) {
            this.label = label;
            this.priority = priority;
        }

        public String getLabel() {
            return label;
        }

        public int getPriority() {
            return priority;
        }
    }

    public record DocumentMetadata(String author, String modificationDate) implements Comparable<DocumentMetadata> {
        @Override
        public int compareTo(DocumentMetadata other) {
            int dateCompare = this.modificationDate.compareTo(other.modificationDate);
            if (dateCompare != 0) {
                return dateCompare;
            }
            return this.author.compareTo(other.author);
        }
    }

    public static abstract class Document implements Comparable<Document> {
        private String title;
        private DocumentMetadata metadata;
        private DocumentStatus status;

        public Document(String title, DocumentMetadata metadata, DocumentStatus status) {
            this.title = title;
            this.metadata = metadata;
            this.status = status;
        }

        public String getTitle() {
            return title;
        }

        public DocumentMetadata getMetadata() {
            return metadata;
        }

        public DocumentStatus getStatus() {
            return status;
        }

        public String getWorkflowHint() {
            return switch (status) {
                case DRAFT -> "Требуется доработка и проверка";
                case REVIEW -> "Ожидает согласования";
                case PUBLISHED -> "Доступен для всех пользователей";
                case ARCHIVED -> "Только для чтения (резервная копия)";
            };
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
            return "Document{title='" + title + "', author='" + metadata.author() + "', date='"
                    + metadata.modificationDate() + "', status=" + status.getLabel() + ", size="
                    + getSizeInBytes() + " bytes}";
        }
    }

    public static class TextDocument extends Document {
        private int wordCount;

        public TextDocument(String title, DocumentMetadata metadata, DocumentStatus status, int wordCount) {
            super(title, metadata, status);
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

        public SpreadsheetDocument(String title, DocumentMetadata metadata, DocumentStatus status, int rows,
                int columns) {
            super(title, metadata, status);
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

        public PresentationDocument(String title, DocumentMetadata metadata, DocumentStatus status, int slideCount) {
            super(title, metadata, status);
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
                new TextDocument("Report 1", new DocumentMetadata("Alice", "2026-12-01"), DocumentStatus.PUBLISHED,
                        1000),
                new TextDocument("Notes", new DocumentMetadata("Alice", "2026-12-02"), DocumentStatus.DRAFT, 500),
                new SpreadsheetDocument("Sales", new DocumentMetadata("Bob", "2026-12-03"), DocumentStatus.REVIEW, 50,
                        5),
                new SpreadsheetDocument("Budget", new DocumentMetadata("Bob", "2026-12-04"), DocumentStatus.ARCHIVED,
                        200, 10),
                new PresentationDocument("Lecture", new DocumentMetadata("Charlie", "2026-12-05"),
                        DocumentStatus.PUBLISHED, 20),
                new PresentationDocument("Pitch", new DocumentMetadata("Charlie", "2026-12-06"), DocumentStatus.REVIEW,
                        10)
        };

        long totalSize = 0;
        System.out.println("=== Processing Document Array ===");
        for (Document doc : docs) {
            System.out.println(doc.getDescription() + " [" + doc.getStatus().getLabel() + "]");
            System.out.println("Workflow: " + doc.getWorkflowHint());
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

        DocumentMetadata[] metadataList = Arrays.stream(docs)
                .map(Document::getMetadata)
                .toArray(DocumentMetadata[]::new);
        Arrays.sort(metadataList);
        System.out.println("\n=== Sorted Metadata Records (by date, then author) ===");
        for (DocumentMetadata meta : metadataList) {
            System.out.println(meta.modificationDate() + " - " + meta.author());
        }
    }
}
