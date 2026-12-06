package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.InvalidLibraryStateException;

public class Magazine extends LibraryItem implements Lendable {
    private final int issueNumber;
    private final PublicationFrequency frequency;
    private boolean available;

    public Magazine(String id, String title, String author, int year, int issueNumber, PublicationFrequency frequency) {
        super(id, title, author, year);
        this.issueNumber = issueNumber;
        this.frequency = frequency;
        this.available = true;
    }

    public Magazine(String id, String title, String author, int year, int issueNumber, PublicationFrequency frequency, boolean available) {
        super(id, title, author, year);
        this.issueNumber = issueNumber;
        this.frequency = frequency;
        this.available = available;
    }

    public int getIssueNumber() { return issueNumber; }
    public PublicationFrequency getFrequency() { return frequency; }
    public boolean isAvailable() { return available; }

    @Override
    public void lend() {
        if (!available) {
            throw new InvalidLibraryStateException("Журнал '" + getTitle() + "' уже выдан.");
        }
        available = false;
    }

    @Override
    public void returnItem() {
        available = true;
    }

    @Override
    public String getDescription() {
        return "Журнал: " + getTitle() + " (" + getAuthor() + ", " + getYear() + "), выпуск №" + issueNumber + ", периодичность: " + frequency.getDescription();
    }

    @Override
    public String toStorageString() {
        return "magazine|" + getId() + "|" + getTitle() + "|" + getAuthor() + "|" + getYear() + "|" + issueNumber + "|" + frequency + "|" + available;
    }

    @Override
    public LibraryItem fromStorageString(String data) {
        String[] parts = data.split("\\|");
        return new Magazine(parts[1], parts[2], parts[3], Integer.parseInt(parts[4]),
            Integer.parseInt(parts[5]), PublicationFrequency.valueOf(parts[6]), Boolean.parseBoolean(parts[7]));
    }
}
