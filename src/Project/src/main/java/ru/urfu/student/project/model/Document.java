package ru.urfu.student.project.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.urfu.student.project.exception.InvalidDocumentStateException;

import java.util.Objects;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = TextDocument.class, name = "text"),
        @JsonSubTypes.Type(value = SpreadsheetDocument.class, name = "spreadsheet"),
        @JsonSubTypes.Type(value = PresentationDocument.class, name = "presentation")
})
public abstract class Document implements Comparable<Document> {
    private String title;
    private DocumentMetadata metadata;
    private DocumentStatus status;

    protected Document() {
    }

    public Document(String title, DocumentMetadata metadata, DocumentStatus status) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название документа не может быть пустым");
        }
        this.title = title;
        this.metadata = Objects.requireNonNull(metadata, "Метаданные документа не могут быть null");
        this.status = Objects.requireNonNull(status, "Статус документа не может быть null");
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

    public void setStatus(DocumentStatus newStatus) {
        Objects.requireNonNull(newStatus, "Новый статус не может быть null");
        if (this.status == DocumentStatus.ARCHIVED && newStatus != DocumentStatus.ARCHIVED) {
            throw new InvalidDocumentStateException(
                    "Нельзя изменить статус архивного документа '" + title + "' на " + newStatus.getLabel());
        }
        this.status = newStatus;
    }

    @JsonIgnore
    public String getWorkflowHint() {
        return switch (status) {
            case DRAFT -> "Требуется доработка и проверка";
            case REVIEW -> "Ожидает согласования";
            case PUBLISHED -> "Доступен для всех пользователей";
            case ARCHIVED -> "Только для чтения (резервная копия)";
        };
    }

    @JsonIgnore
    public abstract String getDescription();

    @JsonIgnore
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
