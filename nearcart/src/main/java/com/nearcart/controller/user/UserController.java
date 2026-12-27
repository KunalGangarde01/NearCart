package com.nearcart.controller.user;

import com.nearcart.dao.user.UserDao;
import com.nearcart.models.user.CustomerOrderModel;
import com.nearcart.view.user.Dashboard.UserData;

import java.util.ArrayList;

public class UserController {

    private UserDao userDao = new UserDao();

    public void saveOrder(UserData.CustomerOrder ord) {
        CustomerOrderModel model = new CustomerOrderModel(
                ord.orderId, UserData.customerEmail.toLowerCase(),
                ord.date, ord.itemsSummary, ord.totalAmount, ord.status
        );
        userDao.saveCustomerOrder(model);
    }

    public void loadOrders(String email) {
        if (email == null || email.trim().isEmpty()) return;
        ArrayList<CustomerOrderModel> list = userDao.getOrdersForCustomer(email);
        UserData.orderList.clear();
        for (int i = 0; i < list.size(); i++) {
            CustomerOrderModel o = list.get(i);
            UserData.orderList.add(new UserData.CustomerOrder(o.orderId, o.date, o.itemsSummary, o.totalAmount, o.status));
        }
    }
}
