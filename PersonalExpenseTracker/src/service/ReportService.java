// Student ID:251-35-200 
package service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import model.Expense;

public class ReportService {

    private ArrayList<Expense> expenses;

    // Constructor
    public ReportService() {
        expenses = new ArrayList<>();
    }

    // Constructor Overloading
    public ReportService(ArrayList<Expense> expenses) {
        this.expenses = new ArrayList<>(expenses);
    }

    // Set Expenses
    public void setExpenses(ArrayList<Expense> expenses) {
        this.expenses = new ArrayList<>(expenses);
    }

    // Get Total Expense
    public double getTotalExpense() {

        double total = 0;

        for (Expense expense : expenses) {
            total += expense.getAmount();
        }

        return total;
    }

    // Category-wise Expense
    public Map<String, Double> getCategoryReport() {

        Map<String, Double> report = new HashMap<>();

        for (Expense expense : expenses) {

            String category = expense.getCategory();

            if (category == null || category.isBlank()) {
                category = "Others";
            }

            report.put(
                category,
                report.getOrDefault(category, 0.0)
                    + expense.getAmount()
            );
        }

        return report;
    }

    // Display Category Report
    public void displayCategoryReport() {

        System.out.println("===== CATEGORY REPORT =====");

        for (Map.Entry<String, Double> entry :
                getCategoryReport().entrySet()) {

            System.out.println(
                entry.getKey() + " : Tk " + entry.getValue()
            );
        }
    }

    // Display Monthly Summary
    public void displayMonthlySummary() {

        System.out.println("===== MONTHLY REPORT =====");
        System.out.println("Total Transactions: " + expenses.size());
        System.out.println("Total Expense: Tk " + getTotalExpense());
    }
}
