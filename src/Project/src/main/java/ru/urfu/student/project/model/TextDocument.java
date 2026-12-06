package ru.urfu.student.project.model;

public class TextDocument extends Document {
    private int wordCount;

    public TextDocument() {
    }

    public TextDocument(String title, DocumentMetadata metadata, DocumentStatus status, int wordCount) {
        super(title, metadata, status);
        if (wordCount < 0) {
            throw new IllegalArgumentException("Количество слов не может быть отрицательным: " + wordCount);
        }
        this.wordCount = wordCount;
    }

    public int getWordCount() {
        return wordCount;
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
