package org.example.exception;

public class ExpenseNotFoundException extends RuntimeException {
    public ExpenseNotFoundException(int id) {
        super("Expense not found with id: " + id);
    }
}
