package ru.urfu.student.project.exception;

public class InvalidLibraryStateException extends RuntimeException {
    public InvalidLibraryStateException(String message) {
        super(message);
    }
}
