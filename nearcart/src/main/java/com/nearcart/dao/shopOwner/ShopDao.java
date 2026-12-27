package com.nearcart.dao.shopOwner;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.nearcart.config.FirebaseConfig;
import com.nearcart.models.shopOwner.ShopOrderModel;
import com.nearcart.models.shopOwner.ShopProductModel;

import java.util.ArrayList;
import java.util.List;

public class ShopDao {

    public void saveProduct(ShopProductModel product) {
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return;
            if (product.id == null || product.id.isEmpty()) {
                product.id = "PROD-" + System.currentTimeMillis();
            }
            db.collection("shop_products").document(product.id).set(product).get();
        } catch (Exception e) {
            System.out.println("ShopDao saveProduct error: " + e.getMessage());
        }
    }

    public ArrayList<ShopProductModel> getAllProducts() {
        ArrayList<ShopProductModel> list = new ArrayList<>();
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return list;
            List<QueryDocumentSnapshot> docs = db.collection("shop_products").get().get().getDocuments();
            for (int i = 0; i < docs.size(); i++) {
                list.add(docs.get(i).toObject(ShopProductModel.class));
            }
        } catch (Exception e) {
            System.out.println("ShopDao getAllProducts error: " + e.getMessage());
        }
        return list;
    }

    public void deleteProduct(String id) {
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null || id == null) return;
            db.collection("shop_products").document(id).delete().get();
        } catch (Exception e) {
            System.out.println("ShopDao deleteProduct error: " + e.getMessage());
        }
    }

    public void saveOrder(ShopOrderModel order) {
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return;
            db.collection("shop_orders").document(order.orderId).set(order).get();
        } catch (Exception e) {
            System.out.println("ShopDao saveOrder error: " + e.getMessage());
        }
    }

    public ArrayList<ShopOrderModel> getAllOrders() {
        ArrayList<ShopOrderModel> list = new ArrayList<>();
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return list;
            List<QueryDocumentSnapshot> docs = db.collection("shop_orders").get().get().getDocuments();
            for (int i = 0; i < docs.size(); i++) {
                list.add(docs.get(i).toObject(ShopOrderModel.class));
            }
        } catch (Exception e) {
            System.out.println("ShopDao getAllOrders error: " + e.getMessage());
        }
        return list;
    }
}
