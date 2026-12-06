package ru.urfu.student.project.model;

public class SpreadsheetDocument extends Document {
    private int rows;
    private int columns;

    public SpreadsheetDocument() {
    }

    public SpreadsheetDocument(String title, DocumentMetadata metadata, DocumentStatus status, int rows, int columns) {
        super(title, metadata, status);
        if (rows < 0 || columns < 0) {
            throw new IllegalArgumentException("Размеры таблицы не могут быть отрицательными: " + rows + "x" + columns);
        }
        this.rows = rows;
        this.columns = columns;
    }

    public int getRows() {
        return rows;
    }

    public int getColumns() {
        return columns;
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
