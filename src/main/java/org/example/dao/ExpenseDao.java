package org.example.dao;

import org.example.model.Expense;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ExpenseDao {
    void add(Expense expense) throws SQLException;
    List<Expense> findAll() throws SQLException;
    Optional<Expense> findById(int id) throws SQLException;
}