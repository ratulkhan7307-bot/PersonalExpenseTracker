// Student ID:251-35-200 
package interfaces;

import java.util.ArrayList;
import model.Expense;

public interface ExpenseOperations {

    // Add New Expense
    void addExpense(Expense expense);

    // Update Existing Expense
    void updateExpense(Expense expense);

    // Delete Expense
    void deleteExpense(int expenseId);

    // Get All Expenses
    ArrayList<Expense> getAllExpenses();

    // Search Expense
    Expense searchExpense(int expenseId);

    // Calculate Total Expense
    double getTotalExpense();
}
