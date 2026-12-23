package org.example.dao;

import org.example.model.Expense;
import org.example.util.DbConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ExpenseDaoImpl implements ExpenseDao {

    @Override
    public void add(Expense expense) throws SQLException {
        String sql = "INSERT INTO expenses (user_id, category_id, amount, description, expense_date) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, expense.getUserId());
            ps.setInt(2, expense.getCategoryId());
            ps.setBigDecimal(3, expense.getAmount());
            ps.setString(4, expense.getDescription());
            ps.setDate(5, Date.valueOf(expense.getExpenseDate()));
            ps.executeUpdate();
        }
    }

    @Override
    public List<Expense> findAll() throws SQLException {
        List<Expense> list = new ArrayList<>();
        String sql = "SELECT id, user_id, category_id, amount, description, expense_date FROM expenses";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    @Override
    public Optional<Expense> findById(int id) throws SQLException {
        String sql = "SELECT id, user_id, category_id, amount, description, expense_date "
                + "FROM expenses WHERE id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapRow(rs));
                }
            }
        }
        return Optional.empty();
    }

    private Expense mapRow(ResultSet rs) throws SQLException {
        return new Expense(
                rs.getInt("id"),
                rs.getInt("user_id"),
                rs.getInt("category_id"),
                rs.getBigDecimal("amount"),
                rs.getString("description"),
                rs.getDate("expense_date").toLocalDate()
        );
    }
}