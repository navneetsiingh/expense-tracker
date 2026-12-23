package org.example.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense {
    private int id;
    private int userId;
    private int categoryId;
    private BigDecimal ammount;
    private String description;
    private LocalDate expenseDate;

    public Expense(int id, int userId, int categoryId, BigDecimal ammount, String description, LocalDate expenseDate) {
        this.id = id;
        this.userId = userId;
        this.categoryId = categoryId;
        this.ammount = ammount;
        this.description = description;
        this.expenseDate = expenseDate;
    }

    public int getId(){
        return id;
    }
    public int getUserId(){
        return userId;
    }
    public int getCategoryId(){
        return categoryId;
    }
    public BigDecimal getAmount(){
        return ammount;
    }
    public String getDescription(){
        return description;
    }
    public LocalDate getExpenseDate(){
        return expenseDate;
    }

    @Override
    public String toString() {
        return "Expense{id=" + id + ", userId=" + userId + ", categoryId=" + categoryId + ", ammount=" + ammount + ", description=" + description + ", expenseDate=" + expenseDate + '}';
    }
}
