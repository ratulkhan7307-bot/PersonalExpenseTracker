
 // Student ID:251-35-200

package service;

import java.util.ArrayList;

import interfaces.ExpenseOperations;
import model.Expense;

public class ExpenseService implements ExpenseOperations {

    private ArrayList<Expense> expenses;

    // Constructor
    public ExpenseService() {
        expenses = new ArrayList<>();
    }

    // Add Expense
    @Override
    public void addExpense(Expense expense) {

        if (expense == null) {
            throw new IllegalArgumentException("Expense cannot be null!");
        }

        if (expense.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero!");
        }

        if (searchExpense(expense.getExpenseId()) != null) {
            throw new IllegalArgumentException("Expense ID already exists!");
        }

        expenses.add(expense);
    }

    // Update Expense
    @Override
    public void updateExpense(Expense expense) {

        if (expense == null) {
            throw new IllegalArgumentException("Invalid expense!");
        }

        for (int i = 0; i < expenses.size(); i++) {

            if (expenses.get(i).getExpenseId() == expense.getExpenseId()) {
                expenses.set(i, expense);
                return;
            }
        }

        throw new IllegalArgumentException("Expense not found!");
    }

    // Delete Expense
    @Override
    public void deleteExpense(int expenseId) {

        boolean removed = expenses.removeIf(
            expense -> expense.getExpenseId() == expenseId
        );

        if (!removed) {
            throw new IllegalArgumentException("Expense not found!");
        }
    }

    // Get All Expenses
    @Override
    public ArrayList<Expense> getAllExpenses() {
        return new ArrayList<>(expenses);
    }

    // Search Expense
    @Override
    public Expense searchExpense(int expenseId) {

        for (Expense expense : expenses) {

            if (expense.getExpenseId() == expenseId) {
                return expense;
            }
        }

        return null;
    }

    // Calculate Total Expense
    @Override
    public double getTotalExpense() {

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }

    // Remove Expense by Index
    public void removeExpenseByIndex(int index) {

        if (index >= 0 && index < expenses.size()) {
            expenses.remove(index);
        }
    }

    // Check Expense Exists
    public boolean containsExpense(Expense expense) {
        return expenses.contains(expense);
    }

    // Check Empty List
    public boolean isExpenseListEmpty() {
        return expenses.isEmpty();
    }

    // Find Expense Index
    public int findExpenseIndex(Expense expense) {
        return expenses.indexOf(expense);
    }

    // Add Multiple Expenses
    public void addMultipleExpenses(ArrayList<Expense> newExpenses) {

        if (newExpenses != null) {
            expenses.addAll(newExpenses);
        }
    }

    // Exception Handling using try-catch
    public void addExpenseSafely(Expense expense) {

        try {
            addExpense(expense);
            System.out.println("Expense added successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Nested try-catch Exception Handling
    public void updateExpenseSafely(Expense expense) {

        try {

            if (expense == null) {
                throw new IllegalArgumentException("Expense cannot be null!");
            }

            try {
                updateExpense(expense);
                System.out.println("Expense updated successfully!");

            } catch (IllegalArgumentException e) {
                System.out.println("Update Error: " + e.getMessage());
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Validation Error: " + e.getMessage());
        }
    }

}
