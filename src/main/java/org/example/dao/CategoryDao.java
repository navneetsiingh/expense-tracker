package org.example.dao;

import org.example.model.Category;
import java.sql.SQLException;
import java.util.List;

public interface CategoryDao {
    void add(String name) throws SQLException;
    List<Category> findAll() throws SQLException;
}
