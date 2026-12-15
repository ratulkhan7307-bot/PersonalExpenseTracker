// Student ID:251-35-200 
package model;

public class Student extends Person {

    private String studentId;
    private double monthlyBudget;

    // Default Constructor
    public Student() {
        super();
    }

    // Parameterized Constructor
    public Student(String name, String email, String phone,
                   String studentId, double monthlyBudget) {

        super(name, email, phone);

        this.studentId = studentId;
        this.monthlyBudget = monthlyBudget;
    }

    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public double getMonthlyBudget() {
        return monthlyBudget;
    }

    public void setMonthlyBudget(double monthlyBudget) {
        this.monthlyBudget = monthlyBudget;
    }

    // Method Overriding
    @Override
    public String getRole() {
        return "Student";
    }

    // Display Student Information
    @Override
    public void displayProfile() {
        super.displayProfile();

        System.out.println("Student ID: " + studentId);
        System.out.println("Monthly Budget: Tk " + monthlyBudget);
    }
}
