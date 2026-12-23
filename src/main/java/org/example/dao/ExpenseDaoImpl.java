package org.example.dao;

import org.example.exception.ExpenseNotFoundException;
import org.example.model.Expense;
import org.example.util.DbConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

public class ExpenseDaoImpl implements ExpenseDao {

    @Override
    public List<Expense> findByDateRange(LocalDate from, LocalDate to) throws SQLException {
        List<Expense> list = new ArrayList<>();
        String sql = "SELECT id, user_id, category_id, amount, description, expense_date "
                + "FROM expenses WHERE expense_date BETWEEN ? AND ? ORDER BY expense_date";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(from));
            ps.setDate(2, Date.valueOf(to));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;

    }


    @Override
    public List<Expense> findByCategory(int categoryId) throws SQLException {
        List<Expense> list = new ArrayList<>();
        String sql = "SELECT id, user_id, category_id, amount, description, expense_date "
                + "FROM expenses WHERE category_id = ? ORDER BY expense_date";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }


    @Override
    public BigDecimal totalSpent() throws SQLException {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM expenses";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getBigDecimal(1);
        }
    }

    @Override
    public Map<String, BigDecimal> totalByCategory() throws SQLException {
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        String sql = "SELECT c.name, SUM(e.amount) AS total "

                + "FROM expenses e JOIN categories c ON e.category_id = c.id "
                + "GROUP BY c.name ORDER BY total DESC";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.put(rs.getString("name"), rs.getBigDecimal("total"));
            }
        }
        return result;
    }






    @Override
    public void update(Expense expense) throws SQLException {
        String sql = "UPDATE expenses SET category_id = ?, amount = ?, description = ?, expense_date = ? "
                + "WHERE id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, expense.getCategoryId());
            ps.setBigDecimal(2, expense.getAmount());
            ps.setString(3, expense.getDescription());
            ps.setDate(4, Date.valueOf(expense.getExpenseDate()));
            ps.setInt(5, expense.getId());
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new ExpenseNotFoundException(expense.getId());
            }
        }
    }

    @Override
    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM expenses WHERE id = ?";
        try (Connection conn = DbConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new ExpenseNotFoundException(id);
            }
        }
    }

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
        String sql = "SELECT id, user_id, category_id, amount, description, expense_date "
                + "FROM expenses ORDER BY id";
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