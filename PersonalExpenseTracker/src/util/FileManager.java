// Student ID:251-35-200 
package util;

import java.io.*;
import java.util.ArrayList;
import model.Expense;

public class FileManager {

    private static final String FILE_PATH = "expenses.dat";

    // Save Expenses
    public static void saveExpenses(ArrayList<Expense> expenses) {
        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(FILE_PATH))) {

            output.writeObject(expenses);
            System.out.println("Expenses saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving expenses: " + e.getMessage());
        }
    }

    // Load Expenses
    @SuppressWarnings("unchecked")
    public static ArrayList<Expense> loadExpenses() {

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(FILE_PATH))) {

            return (ArrayList<Expense>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading expenses: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
