package org.example.dao;

import org.example.model.Expense;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ExpenseDao {
    void add(Expense expense) throws SQLException;
    List<Expense> findAll() throws SQLException;
    Optional<Expense> findById(int id) throws SQLException;

    void update(Expense expense) throws SQLException;
    void delete(int id) throws SQLException;


    List<Expense> findByCategory(int categoryId) throws SQLException;
    List<Expense> findByDateRange(LocalDate from, LocalDate to) throws SQLException;
    BigDecimal totalSpent() throws SQLException;
    Map<String, BigDecimal> totalByCategory() throws SQLException;
}