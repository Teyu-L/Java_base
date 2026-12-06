package ru.urfu.student.project.model;

public interface Lendable {
    void lend();
    void returnItem();
    boolean isAvailable();
}
