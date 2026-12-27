package com.nearcart.dao.admin;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.UserRecord;
import com.nearcart.config.FirebaseConfig;
import com.nearcart.models.admin.MasterItemModel;
import com.nearcart.models.admin.UserAccountModel;

import java.util.ArrayList;
import java.util.List;

public class AdminDao {

    // Save or update a Master Catalog item in Firestore
    public void saveMasterItem(MasterItemModel item) {
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return;
            if (item.id == null || item.id.isEmpty()) {
                item.id = "ITEM-" + System.currentTimeMillis();
            }
            db.collection("master_catalog").document(item.id).set(item).get();
        } catch (Exception e) {
            System.out.println("AdminDao saveMasterItem error: " + e.getMessage());
        }
    }

    // Load all Master Catalog items from Firestore
    public ArrayList<MasterItemModel> getAllMasterItems() {
        ArrayList<MasterItemModel> list = new ArrayList<>();
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return list;
            List<QueryDocumentSnapshot> docs = db.collection("master_catalog").get().get().getDocuments();
            for (int i = 0; i < docs.size(); i++) {
                MasterItemModel item = docs.get(i).toObject(MasterItemModel.class);
                list.add(item);
            }
        } catch (Exception e) {
            System.out.println("AdminDao getAllMasterItems error: " + e.getMessage());
        }
        return list;
    }

    // Delete a Master Catalog item from Firestore
    public void deleteMasterItem(String id) {
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null || id == null) return;
            db.collection("master_catalog").document(id).delete().get();
        } catch (Exception e) {
            System.out.println("AdminDao deleteMasterItem error: " + e.getMessage());
        }
    }

    // Register user in Firebase Auth + Firestore users collection
    public String registerAccount(String name, String email, String phone, String password, String role) {
        try {
            FirebaseAuth auth = FirebaseConfig.getAuth();
            Firestore db = FirebaseConfig.getFirestore();
            if (auth == null || db == null) {
                return "Firebase is not connected. Check JSON file & Maven dependencies.";
            }

            String uid;
            try {
                UserRecord existing = auth.getUserByEmail(email);
                uid = existing.getUid();
                return "Account with this email already exists.";
            } catch (Exception notFound) {
                UserRecord.CreateRequest req = new UserRecord.CreateRequest()
                        .setEmail(email)
                        .setPassword(password)
                        .setDisplayName(name);
                UserRecord created = auth.createUser(req);
                uid = created.getUid();
            }

            String hash = FirebaseConfig.hashPassword(password);
            UserAccountModel user = new UserAccountModel(uid, name, email, phone, role, hash, "Active");
            db.collection("users").document(email.toLowerCase()).set(user).get();
            System.out.println("Registered user in Firebase: " + email + " (" + role + ")");
            return "OK";
        } catch (Exception e) {
            e.printStackTrace();
            return "Signup error: " + e.getMessage();
        }
    }

    // Verify login against Firestore users collection
    public UserAccountModel loginAccount(String email, String password) {
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return null;
            var snap = db.collection("users").document(email.toLowerCase()).get().get();
            if (!snap.exists()) {
                return null;
            }
            UserAccountModel user = snap.toObject(UserAccountModel.class);
            if (user != null && user.passwordHash != null && user.passwordHash.equals(FirebaseConfig.hashPassword(password))) {
                return user;
            }
        } catch (Exception e) {
            System.out.println("AdminDao loginAccount error: " + e.getMessage());
        }
        return null;
    }

    // Load all registered users from Firestore
    public ArrayList<UserAccountModel> getAllUsers() {
        ArrayList<UserAccountModel> list = new ArrayList<>();
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return list;
            List<QueryDocumentSnapshot> docs = db.collection("users").get().get().getDocuments();
            for (int i = 0; i < docs.size(); i++) {
                list.add(docs.get(i).toObject(UserAccountModel.class));
            }
        } catch (Exception e) {
            System.out.println("AdminDao getAllUsers error: " + e.getMessage());
        }
        return list;
    }
}
