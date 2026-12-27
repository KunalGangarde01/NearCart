package com.nearcart.models.admin;

public class UserAccountModel {
    public String uid;
    public String name;
    public String email;
    public String phone;
    public String role; // "customer", "shopOwner", "rider", "admin"
    public String passwordHash;
    public String status; // "Active", "Blocked"

    public UserAccountModel() {
    }

    public UserAccountModel(String uid, String name, String email, String phone, String role, String passwordHash, String status) {
        this.uid = uid;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.passwordHash = passwordHash;
        this.status = status;
    }
}
