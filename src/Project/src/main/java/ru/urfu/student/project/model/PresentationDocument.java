package ru.urfu.student.project.model;

public class PresentationDocument extends Document {
    private int slideCount;

    public PresentationDocument() {
    }

    public PresentationDocument(String title, DocumentMetadata metadata, DocumentStatus status, int slideCount) {
        super(title, metadata, status);
        if (slideCount < 0) {
            throw new IllegalArgumentException("Количество слайдов не может быть отрицательным: " + slideCount);
        }
        this.slideCount = slideCount;
    }

    public int getSlideCount() {
        return slideCount;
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
