package com.nearcart.controller.admin;

import com.nearcart.dao.admin.AdminDao;
import com.nearcart.models.admin.MasterItemModel;
import com.nearcart.models.admin.UserAccountModel;
import com.nearcart.view.admin.Dashboard.AdminData;

import java.util.ArrayList;

public class AdminController {

    private AdminDao adminDao = new AdminDao();

    public String registerUser(String name, String email, String phone, String password, String role) {
        if (name == null || name.trim().isEmpty()) return "Please enter name.";
        if (email == null || !email.contains("@")) return "Please enter a valid email.";
        if (password == null || password.length() < 6) return "Password must be at least 6 characters.";
        return adminDao.registerAccount(name.trim(), email.trim(), phone.trim(), password, role);
    }

    public UserAccountModel loginUser(String email, String password) {
        if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
            return null;
        }
        return adminDao.loginAccount(email.trim(), password);
    }

    public void loadMasterCatalog() {
        ArrayList<MasterItemModel> items = adminDao.getAllMasterItems();
        AdminData.masterCatalogList.clear();
        for (int i = 0; i < items.size(); i++) {
            MasterItemModel m = items.get(i);
            AdminData.masterCatalogList.add(new AdminData.MasterItem(m.name, m.brand, m.category, m.sizeBadge, m.variant, m.price, m.mrp, m.imageUrl));
        }
    }

    public void addOrUpdateMasterItem(String id, String name, String brand, String category, String size, String variant, int price, int mrp) {
        addOrUpdateMasterItem(id, name, brand, category, size, variant, price, mrp, "");
    }

    public void addOrUpdateMasterItem(String id, String name, String brand, String category, String size, String variant, int price, int mrp, String imageUrl) {
        MasterItemModel model = new MasterItemModel(id, name, brand, category, size, variant, price, mrp, imageUrl);
        adminDao.saveMasterItem(model);
    }

    public void deleteMasterItem(String id) {
        adminDao.deleteMasterItem(id);
    }

    public void loadUsers() {
        ArrayList<UserAccountModel> users = adminDao.getAllUsers();
        AdminData.userList.clear();
        for (int i = 0; i < users.size(); i++) {
            UserAccountModel u = users.get(i);
            AdminData.userList.add(new AdminData.UserItem(u.name, u.role, u.email, u.phone, u.status));
        }
    }
}
