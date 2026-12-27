package com.nearcart.controller.rider;

import com.nearcart.dao.rider.RiderDao;
import com.nearcart.models.rider.RiderTaskModel;
import com.nearcart.view.rider.Dashboard.RiderData;

import java.util.ArrayList;

public class RiderController {

    private RiderDao riderDao = new RiderDao();

    public void loadTasks() {
        ArrayList<RiderTaskModel> list = riderDao.getAllTasks();
        RiderData.taskList.clear();
        for (int i = 0; i < list.size(); i++) {
            RiderTaskModel t = list.get(i);
            RiderData.taskList.add(new RiderData.DeliveryTask(
                    t.taskId, t.orderId, t.shopName, t.shopAddress,
                    t.customerName, t.customerAddress, t.customerPhone,
                    t.distanceKm, t.payoutAmount, t.itemsSummary, t.status, t.timeAgo
            ));
        }
    }

    public void saveTask(RiderData.DeliveryTask t) {
        RiderTaskModel model = new RiderTaskModel(
                t.taskId, t.orderId, t.shopName, t.shopAddress,
                t.customerName, t.customerAddress, t.customerPhone,
                t.distanceKm, t.payoutAmount, t.itemsSummary, t.status, t.timeAgo
        );
        riderDao.saveTask(model);
    }
}
