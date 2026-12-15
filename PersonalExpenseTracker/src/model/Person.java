// Student ID:251-35-200 
package model;

public abstract class Person {

    private String name;
    private String email;
    private String phone;

    // Default Constructor
    public Person() {
    }

    // Parameterized Constructor
    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Abstract Method
    public abstract String getRole();

    // Display Personal Information
    public void displayProfile() {
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Role: " + getRole());
    }
}
