package com.nearcart.dao.rider;

import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.nearcart.config.FirebaseConfig;
import com.nearcart.models.rider.RiderTaskModel;

import java.util.ArrayList;
import java.util.List;

public class RiderDao {

    public void saveTask(RiderTaskModel task) {
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return;
            db.collection("rider_tasks").document(task.taskId).set(task).get();
        } catch (Exception e) {
            System.out.println("RiderDao saveTask error: " + e.getMessage());
        }
    }

    public ArrayList<RiderTaskModel> getAllTasks() {
        ArrayList<RiderTaskModel> list = new ArrayList<>();
        try {
            Firestore db = FirebaseConfig.getFirestore();
            if (db == null) return list;
            List<QueryDocumentSnapshot> docs = db.collection("rider_tasks").get().get().getDocuments();
            for (int i = 0; i < docs.size(); i++) {
                list.add(docs.get(i).toObject(RiderTaskModel.class));
            }
        } catch (Exception e) {
            System.out.println("RiderDao getAllTasks error: " + e.getMessage());
        }
        return list;
    }
}
