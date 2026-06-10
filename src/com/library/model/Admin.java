package com.library.model;


public class Admin extends User {

    private String role;

    public Admin(int id, String name, String role) {
        super(id, name);
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void displayAdminDetails() {

        System.out.println("Admin Details");
        System.out.println("ID      : " + id);
        System.out.println("Name    : " + name);
        System.out.println("Role    : " + role);
    }

    @Override
    public String toString() {

        return "Admin [id=" + id +
                ", name=" + name +
                ", role=" + role + "]";
    }
}