// Student ID:251-35-200 
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Map;
import java.util.prefs.Preferences;
import model.Expense;
import service.ExpenseService;
import service.BudgetService;
import service.ReportService;
import util.FileManager;

public class ExpenseManagementGUI extends JFrame {

    private ExpenseService expenseService = new ExpenseService();
    private BudgetService budgetService = new BudgetService();
    private ReportService reportService = new ReportService();
    private Preferences preferences = Preferences.userNodeForPackage(ExpenseManagementGUI.class);

    private JTextField nameField, amountField, descriptionField, searchField, budgetField;
    private JComboBox<String> categoryBox;
    private JTable expenseTable;
    private DefaultTableModel tableModel;
    private JLabel totalLabel, remainingLabel, transactionLabel, budgetStatusLabel, budgetUsageLabel;
    private int nextId = 1;

    public ExpenseManagementGUI() {
        loadSavedExpenses();
        loadMonthlyBudget();

        setTitle("Personal Expense Management System");
        setSize(1200, 750);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        createHeader();

        JPanel content = new JPanel(new BorderLayout(10, 10));
        content.setBackground(new Color(245, 247, 250));
        content.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        content.add(createDashboard(), BorderLayout.NORTH);
        content.add(createMainContent(), BorderLayout.CENTER);
        add(content, BorderLayout.CENTER);

        refreshTable();
        updateDashboard();
    }

    // Load saved data
    private void loadSavedExpenses() {
        for (Expense e : FileManager.loadExpenses()) {
            try {
                expenseService.addExpense(e);
                nextId = Math.max(nextId, e.getExpenseId() + 1);
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    private void loadMonthlyBudget() {
        double b = preferences.getDouble("budget_" + YearMonth.now(), 0);
        if (b > 0) budgetService.setMonthlyBudget(b);
    }

    // Header
    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(25, 35, 55));
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("PERSONAL EXPENSE TRACKER");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel subtitle = new JLabel("Manage your monthly budget and daily expenses");
        subtitle.setForeground(new Color(200, 210, 225));

        JPanel text = new JPanel(new GridLayout(2, 1, 5, 5));
        text.setOpaque(false);
        text.add(title);
        text.add(subtitle);
        header.add(text, BorderLayout.WEST);
        add(header, BorderLayout.NORTH);
    }

    // Dashboard
    private JPanel createDashboard() {
        JPanel wrapper = new JPanel();
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setBackground(new Color(245, 247, 250));

        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 15));
        cards.setBackground(new Color(245, 247, 250));

        totalLabel = new JLabel("Tk 0.00");
        remainingLabel = new JLabel("Tk 0.00");
        transactionLabel = new JLabel("0");

        cards.add(createCard("THIS MONTH'S EXPENSE", totalLabel));
        cards.add(createCard("REMAINING BUDGET", remainingLabel));
        cards.add(createCard("MONTHLY TRANSACTIONS", transactionLabel));

        budgetField = new JTextField(15);
        JButton setButton = button("Set Budget", new Color(35, 140, 90));
        setButton.addActionListener(e -> setBudget());

        JPanel budget = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        budget.setBackground(new Color(245, 247, 250));
        budget.add(new JLabel("Set Monthly Budget (Tk):"));
        budget.add(budgetField);
        budget.add(setButton);

        budgetUsageLabel = new JLabel("Budget Usage: 0%");
        budgetUsageLabel.setFont(new Font("Arial", Font.BOLD, 12));
        budgetStatusLabel = new JLabel("Please set your monthly budget.");
        budgetStatusLabel.setFont(new Font("Arial", Font.BOLD, 13));

        JPanel status = new JPanel(new GridLayout(2, 1, 5, 5));
        status.setBackground(new Color(245, 247, 250));
        status.add(budgetUsageLabel);
        status.add(budgetStatusLabel);

        wrapper.add(cards);
        wrapper.add(budget);
        wrapper.add(status);
        return wrapper;
    }

    private JPanel createCard(String heading, JLabel value) {
        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(225, 230, 238)),
            BorderFactory.createEmptyBorder(12, 15, 12, 15)));

        JLabel title = new JLabel(heading);
        title.setFont(new Font("Arial", Font.BOLD, 12));
        title.setForeground(Color.GRAY);
        value.setFont(new Font("Arial", Font.BOLD, 22));
        value.setForeground(new Color(35, 85, 145));
        card.add(title);
        card.add(value);
        return card;
    }

    private JPanel createMainContent() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 15, 15));
        panel.setBackground(new Color(245, 247, 250));
        panel.add(createExpenseForm());
        panel.add(createExpenseTable());
        return panel;
    }

    // Expense form
    private JPanel createExpenseForm() {
        JPanel form = new JPanel(new GridLayout(0, 1, 8, 8));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("Add / Manage Expense"));

        nameField = new JTextField();
        amountField = new JTextField();
        descriptionField = new JTextField();

        categoryBox = new JComboBox<>(new String[]{
            "Food & Grocery", "Education", "Transport", "Shopping",
            "Entertainment", "Bills", "Others"
        });

        form.add(new JLabel("Expense Name"));
        form.add(nameField);
        form.add(new JLabel("Category"));
        form.add(categoryBox);
        form.add(new JLabel("Amount (Tk)"));
        form.add(amountField);
        form.add(new JLabel("Description"));
        form.add(descriptionField);

        JPanel buttons = new JPanel(new GridLayout(2, 2, 8, 8));
        buttons.setBackground(Color.WHITE);

        String[] names = {"Add Expense", "Update Expense", "Delete Expense", "Clear Fields"};
        Color[] colors = {
            new Color(35, 140, 90), new Color(40, 110, 180),
            new Color(200, 65, 65), new Color(100, 110, 125)
        };

        Runnable[] actions = {
            this::addExpense, this::updateExpense,
            this::deleteExpense, this::clearFields
        };

        for (int i = 0; i < names.length; i++) {
            JButton b = button(names[i], colors[i]);
            b.addActionListener(e -> actions[Integer.parseInt(b.getName())].run());
            b.setName(String.valueOf(i));
            buttons.add(b);
        }

        form.add(buttons);
        return form;
    }

    // Expense table and search
    private JPanel createExpenseTable() {
        JPanel panel = new JPanel(new BorderLayout(5, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createTitledBorder("Expense Records"));

        tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Category", "Amount", "Date", "Description"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        expenseTable = new JTable(tableModel);
        expenseTable.setRowHeight(25);
        expenseTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        int[] widths = {40, 100, 110, 80, 90, 180};
        for (int i = 0; i < widths.length; i++)
            expenseTable.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);

        expenseTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        expenseTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) fillSelectedExpense();
        });

        panel.add(new JScrollPane(expenseTable), BorderLayout.CENTER);

        searchField = new JTextField();
        searchField.setToolTipText("Search by ID, Name, Date or Amount");

        JButton search = button("Search", new Color(40, 110, 180));
        JButton refresh = button("Refresh", new Color(100, 110, 125));
        JButton report = button("Monthly Report", new Color(35, 140, 90));

        search.addActionListener(e -> searchExpense());
        searchField.addActionListener(e -> searchExpense());

        refresh.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
            updateDashboard();
        });

        report.addActionListener(e -> showMonthlyReport());

        JPanel tools = new JPanel(new GridLayout(2, 2, 5, 5));
        tools.setBackground(Color.WHITE);
        tools.add(searchField);
        tools.add(search);
        tools.add(refresh);
        tools.add(report);
        panel.add(tools, BorderLayout.NORTH);

        return panel;
    }

    private JButton button(String name, Color color) {
        JButton b = new JButton(name);
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        return b;
    }

    // Budget
    private void setBudget() {
        try {
            double budget = Double.parseDouble(budgetField.getText().trim());
            budgetService.setMonthlyBudget(budget);
            preferences.putDouble("budget_" + YearMonth.now(), budget);
            preferences.flush();
            updateDashboard();
            JOptionPane.showMessageDialog(this, "Monthly budget saved successfully!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid budget amount!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Could not save budget: " + e.getMessage());
        }
    }

    private double readAmount() {
        double amount = Double.parseDouble(amountField.getText().trim());
        if (amount <= 0) throw new IllegalArgumentException("Amount must be greater than zero!");
        return amount;
    }

    // Add expense
    private void addExpense() {
        try {
            String name = nameField.getText().trim();
            if (name.isEmpty() || amountField.getText().trim().isEmpty())
                throw new IllegalArgumentException("Please enter expense name and amount!");

            expenseService.addExpense(new Expense(
                nextId, name, (String) categoryBox.getSelectedItem(),
                readAmount(), LocalDate.now(), descriptionField.getText().trim()));

            nextId++;
            saveAndRefresh();
            clearFields();
            JOptionPane.showMessageDialog(this, "Expense added successfully!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // Update expense
    private void updateExpense() {
        int row = expenseTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an expense!");
            return;
        }

        try {
            int id = (int) tableModel.getValueAt(row, 0);
            String name = nameField.getText().trim();

            if (name.isEmpty() || amountField.getText().trim().isEmpty())
                throw new IllegalArgumentException("Name and amount are required!");

            Expense old = expenseService.searchExpense(id);
            if (old == null) throw new IllegalArgumentException("Expense not found!");

            expenseService.updateExpense(new Expense(
                id, name, (String) categoryBox.getSelectedItem(),
                readAmount(), old.getDate(), descriptionField.getText().trim()));

            saveAndRefresh();
            clearFields();
            JOptionPane.showMessageDialog(this, "Expense updated successfully!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid amount!");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // Delete expense
    private void deleteExpense() {
        int row = expenseTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select an expense!");
            return;
        }

        if (JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this expense?",
            "Confirm Delete", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                expenseService.deleteExpense((int) tableModel.getValueAt(row, 0));
                saveAndRefresh();
                clearFields();
                JOptionPane.showMessageDialog(this, "Expense deleted successfully!");
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }

    // Search by ID, Name, Date or Amount
    private void searchExpense() {
        String key = searchField.getText().trim().toLowerCase();
        if (key.isEmpty()) return;

        tableModel.setRowCount(0);
        int found = 0;

        for (Expense e : expenseService.getAllExpenses()) {
            if (String.valueOf(e.getExpenseId()).contains(key) ||
                e.getExpenseName().toLowerCase().contains(key) ||
                String.valueOf(e.getDate()).contains(key) ||
                String.valueOf(e.getAmount()).contains(key)) {
                addExpenseRow(e);
                found++;
            }
        }

        JOptionPane.showMessageDialog(this,
            found == 0 ? "No matching expense found!" : found + " expense(s) found!");
    }

    private void fillSelectedExpense() {
        int row = expenseTable.getSelectedRow();
        if (row == -1) return;

        Expense e = expenseService.searchExpense((int) tableModel.getValueAt(row, 0));
        if (e != null) {
            nameField.setText(e.getExpenseName());
            amountField.setText(String.valueOf(e.getAmount()));
            categoryBox.setSelectedItem(e.getCategory());
            descriptionField.setText(e.getDescription() == null ? "" : e.getDescription());
        }
    }

    private void clearFields() {
        nameField.setText("");
        amountField.setText("");
        descriptionField.setText("");
        categoryBox.setSelectedIndex(0);
        expenseTable.clearSelection();
    }

    // Table operations
    private void addExpenseRow(Expense e) {
        tableModel.addRow(new Object[]{
            e.getExpenseId(), e.getExpenseName(), e.getCategory(),
            e.getAmount(), e.getDate(),
            e.getDescription() == null ? "" : e.getDescription()
        });
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Expense e : expenseService.getAllExpenses()) addExpenseRow(e);
    }

    private void saveAndRefresh() {
        FileManager.saveExpenses(expenseService.getAllExpenses());
        refreshTable();
        updateDashboard();
    }

    // Monthly expenses
    private ArrayList<Expense> getCurrentMonthExpenses() {
        ArrayList<Expense> monthly = new ArrayList<>();
        YearMonth current = YearMonth.now();

        for (Expense e : expenseService.getAllExpenses())
            if (e.getDate() != null && YearMonth.from(e.getDate()).equals(current))
                monthly.add(e);

        return monthly;
    }

    private double calculateTotal(ArrayList<Expense> expenses) {
        double total = 0;
        for (Expense e : expenses) total += e.getAmount();
        return total;
    }

    // Dashboard update
    private void updateDashboard() {
        ArrayList<Expense> monthly = getCurrentMonthExpenses();
        double total = calculateTotal(monthly);
        double budget = budgetService.getMonthlyBudget();
        double remaining = budgetService.getRemainingBudget(total);

        reportService.setExpenses(monthly);
        totalLabel.setText(String.format("Tk %.2f", total));
        transactionLabel.setText(String.valueOf(monthly.size()));

        if (budget <= 0) {
            remainingLabel.setText("Not Set");
            budgetUsageLabel.setText("Budget Usage: Not Set");
            budgetStatusLabel.setText("Please set your monthly budget.");
            remainingLabel.setForeground(Color.GRAY);
            budgetStatusLabel.setForeground(Color.GRAY);
            return;
        }

        remainingLabel.setText(String.format("Tk %.2f", remaining));
        double usage = budgetService.getBudgetUsage(total);
        budgetUsageLabel.setText(String.format("Budget Usage: %.1f%%", usage));
        budgetStatusLabel.setText(budgetService.getBudgetStatus(total));

        Color color = remaining < 0 ? Color.RED :
            usage >= 80 ? new Color(200, 130, 0) : new Color(35, 140, 90);

        remainingLabel.setForeground(remaining < 0 ? Color.RED :
            usage >= 80 ? new Color(200, 130, 0) : new Color(35, 85, 145));
        budgetStatusLabel.setForeground(color);
    }

    // Monthly report
    private void showMonthlyReport() {
        ArrayList<Expense> monthly = getCurrentMonthExpenses();
        double total = calculateTotal(monthly);
        double budget = budgetService.getMonthlyBudget();

        reportService.setExpenses(monthly);

        StringBuilder report = new StringBuilder();
        report.append("MONTHLY EXPENSE REPORT\n");
        report.append("============================\n");
        report.append("Month: ").append(YearMonth.now()).append("\n");
        report.append("Total Transactions: ").append(monthly.size()).append("\n");
        report.append(String.format("Total Expense: Tk %.2f\n", total));

        if (budget > 0) {
            report.append(String.format("Monthly Budget: Tk %.2f\n", budget));
            report.append(String.format("Remaining Budget: Tk %.2f\n", budget - total));
            report.append(String.format("Budget Usage: %.1f%%\n",
                budgetService.getBudgetUsage(total)));
        } else {
            report.append("Monthly Budget: Not Set\n");
        }

        report.append("\nCATEGORY WISE EXPENSE\n");
        report.append("============================\n");

        Map<String, Double> categories = reportService.getCategoryReport();

        if (categories.isEmpty()) {
            report.append("No expenses recorded this month.\n");
        } else {
            for (Map.Entry<String, Double> e : categories.entrySet())
                report.append(e.getKey()).append(" : Tk ")
                    .append(String.format("%.2f", e.getValue())).append("\n");
        }

        JTextArea area = new JTextArea(report.toString(), 20, 35);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 13));

        JOptionPane.showMessageDialog(this, new JScrollPane(area),
            "Monthly Expense Report", JOptionPane.INFORMATION_MESSAGE);
    }
}
