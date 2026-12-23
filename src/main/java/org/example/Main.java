package org.example;

import org.example.dao.CategoryDao;
import org.example.dao.CategoryDaoImpl;
import org.example.dao.ExpenseDao;
import org.example.dao.ExpenseDaoImpl;
import org.example.exception.ExpenseNotFoundException;
import org.example.model.Category;
import org.example.model.Expense;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    // Pehli baar true rakho, run karo, phir false kar do
    private static final boolean SEED_DATA = false;
    private static final boolean TEST_UPDATE_DELETE = false;

    public static void main(String[] args) {
        testCategories();
        testExpenses();
        testReports();
    }



    private static void testReports() {
        ExpenseDao expenseDao = new ExpenseDaoImpl();
        try {
            System.out.println("Total: " + expenseDao.totalSpent());
            System.out.println("By category: " + expenseDao.totalByCategory());
            System.out.println("Food: " + expenseDao.findByCategory(1));
            System.out.println("Dec 15-31: " + expenseDao.findByDateRange(
                    LocalDate.of(2026, 12, 15), LocalDate.of(2026, 12, 31)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void testCategories() {
        CategoryDao categoryDao = new CategoryDaoImpl();
        try {
            // Categories pehle hi ban chuki hain, isliye add nahi kar rahe
            //            categoryDao.add("Food");
            //            categoryDao.add("Travel");
            //            categoryDao.add("Rent");

            for (Category c : categoryDao.findAll()) {
                System.out.println(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void testExpenses() {
        ExpenseDao expenseDao = new ExpenseDaoImpl();
        try {
            if (SEED_DATA) {
                expenseDao.add(new Expense(0, 1, 1, new BigDecimal("250.50"),
                        "Lunch", LocalDate.of(2026, 12, 20)));
                expenseDao.add(new Expense(0, 1, 2, new BigDecimal("1200"),
                        "Train ticket", LocalDate.of(2026, 12, 21)));
                expenseDao.add(new Expense(0, 1, 3, new BigDecimal("8000"),
                        "Room rent", LocalDate.of(2026, 12, 1)));
            }

            for (Expense expense : expenseDao.findAll()) {
                System.out.println(expense);
            }

            System.out.println(expenseDao.findById(1));
            System.out.println(expenseDao.findById(999));

            if (TEST_UPDATE_DELETE) {
                expenseDao.update(new Expense(1, 1, 1, new BigDecimal("300.00"),
                        "Lunch with friends", LocalDate.of(2026, 12, 20)));
                System.out.println(expenseDao.findById(1));

                expenseDao.delete(3);
                System.out.println(expenseDao.findAll());

                try {
                    expenseDao.delete(999);
                } catch (ExpenseNotFoundException ex) {
                    System.out.println("Caught: " + ex.getMessage());
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}