// Student ID:251-35-200 
package service;

public class BudgetService {

    private double monthlyBudget;

    public BudgetService() {
        this.monthlyBudget = 0;
    }

    public BudgetService(double monthlyBudget) {
        setMonthlyBudget(monthlyBudget);
    }

    public void setMonthlyBudget(double monthlyBudget) {
        if (monthlyBudget <= 0) {
            throw new IllegalArgumentException(
                "Budget must be greater than zero!"
            );
        }
        this.monthlyBudget = monthlyBudget;
    }

    public double getMonthlyBudget() {
        return monthlyBudget;
    }

    public double getRemainingBudget(double totalExpense) {
        return monthlyBudget - totalExpense;
    }

    public double getBudgetUsage(double totalExpense) {
        if (monthlyBudget <= 0) return 0;
        return (totalExpense / monthlyBudget) * 100;
    }

    public String getBudgetStatus(double totalExpense) {

        if (monthlyBudget <= 0) {
            return "Please set your monthly budget.";
        }

        if (totalExpense > monthlyBudget) {
            return "Warning! Monthly budget exceeded!";
        }

        if (totalExpense >= monthlyBudget * 0.80) {
            return "Warning! You have used 80% of your budget.";
        }

        return "Budget is under control.";
    }
}
