package com.nearcart.dao.user;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.nearcart.config.FirebaseConfig;
import com.nearcart.models.user.CustomerOrderModel;

import java.util.ArrayList;
import java.util.List;

public class UserDao {

    public void saveCustomerOrder(CustomerOrderModel order) {
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return;
            db.collection("customer_orders").document(order.orderId).set(order).get();
        } catch (Exception e) {
            System.out.println("UserDao saveCustomerOrder error: " + e.getMessage());
        }
    }

    public ArrayList<CustomerOrderModel> getOrdersForCustomer(String email) {
        ArrayList<CustomerOrderModel> list = new ArrayList<>();
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return list;
            List<QueryDocumentSnapshot> docs = db.collection("customer_orders")
                    .whereEqualTo("customerEmail", email.toLowerCase())
                    .get().get().getDocuments();
            for (int i = 0; i < docs.size(); i++) {
                list.add(docs.get(i).toObject(CustomerOrderModel.class));
            }
        } catch (Exception e) {
            System.out.println("UserDao getOrdersForCustomer error: " + e.getMessage());
        }
        return list;
    }
}
