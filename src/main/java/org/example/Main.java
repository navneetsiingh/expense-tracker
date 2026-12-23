package org.example;

import org.example.dao.CategoryDao;
import org.example.dao.CategoryDaoImpl;
import org.example.model.Category;

public class Main {
    public static void main(String[] args) {
        CategoryDao categoryDao = new CategoryDaoImpl();
        try {
            categoryDao.add("Food");
            categoryDao.add("Travel");
            categoryDao.add("Rent");

            for (Category c : categoryDao.findAll()) {
                System.out.println(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}