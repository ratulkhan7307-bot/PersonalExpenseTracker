// Student ID:251-35-200 
package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Expense implements Serializable {

    private static final long serialVersionUID = 1L;

    private int expenseId;
    private String expenseName;
    private String category;
    private double amount;
    private LocalDate date;
    private String description;

    // Default Constructor
    public Expense() {
    }

    // Parameterized Constructor
    public Expense(int expenseId, String expenseName, double amount) {
        this.expenseId = expenseId;
        this.expenseName = expenseName;
        this.amount = amount;
        this.date = LocalDate.now();
    }

    // Constructor Overloading
    public Expense(int expenseId, String expenseName,
                   String category, double amount,
                   LocalDate date, String description) {

        this.expenseId = expenseId;
        this.expenseName = expenseName;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    // Getters and Setters
    public int getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(int expenseId) {
        this.expenseId = expenseId;
    }

    public String getExpenseName() {
        return expenseName;
    }

    public void setExpenseName(String expenseName) {
        this.expenseName = expenseName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // Display Expense Information
    @Override
    public String toString() {
        return "Expense ID: " + expenseId
                + "\nName: " + expenseName
                + "\nCategory: " + category
                + "\nAmount: " + amount
                + "\nDate: " + date
                + "\nDescription: " + description;
    }
}
