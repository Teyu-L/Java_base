package ru.urfu.student.project.model;

public record LoanRecord(String borrowerName, String loanDate) implements Comparable<LoanRecord> {
    @Override
    public int compareTo(LoanRecord other) {
        return this.loanDate.compareTo(other.loanDate);
    }
}
