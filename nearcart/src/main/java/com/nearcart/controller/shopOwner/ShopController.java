package com.nearcart.controller.shopOwner;

import com.nearcart.dao.shopOwner.ShopDao;
import com.nearcart.models.shopOwner.ShopOrderModel;
import com.nearcart.models.shopOwner.ShopProductModel;
import com.nearcart.view.shopOwner.Dashboard.ShopData;

import java.util.ArrayList;

public class ShopController {

    private ShopDao shopDao = new ShopDao();

    public void loadProducts() {
        ArrayList<ShopProductModel> list = shopDao.getAllProducts();
        ShopData.productList.clear();
        for (int i = 0; i < list.size(); i++) {
            ShopProductModel p = list.get(i);
            ShopData.productList.add(new ShopData.ProductItem(p.name, p.brand, p.category, p.sizeBadge, p.variant, p.price, p.mrp, p.stock, p.status, p.imageUrl, p.storeName));
        }
    }

    public void saveProduct(ShopData.ProductItem item) {
        String id = item.storeName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + item.name.replaceAll("[^a-zA-Z0-9]", "_") + "_" + item.sizeBadge.replaceAll("[^a-zA-Z0-9]", "_");
        ShopProductModel model = new ShopProductModel(id, item.name, item.brand, item.category, item.sizeBadge, item.variant, item.price, item.mrp, item.stock, item.status, item.imageUrl, item.storeName);
        shopDao.saveProduct(model);
    }

    public void deleteProduct(ShopData.ProductItem item) {
        String id = item.storeName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + item.name.replaceAll("[^a-zA-Z0-9]", "_") + "_" + item.sizeBadge.replaceAll("[^a-zA-Z0-9]", "_");
        shopDao.deleteProduct(id);
    }

    public void loadOrders() {
        ArrayList<ShopOrderModel> list = shopDao.getAllOrders();
        ShopData.orderList.clear();
        for (int i = 0; i < list.size(); i++) {
            ShopOrderModel o = list.get(i);
            ShopData.orderList.add(new ShopData.OrderItem(o.orderId, o.date, o.customerName, o.customerPhone, o.address, o.itemsText, o.totalAmount, o.courierName, o.status));
        }
    }

    public void saveOrder(ShopData.OrderItem o) {
        ShopOrderModel model = new ShopOrderModel(o.orderId, o.date, o.customerName, o.customerPhone, o.address, o.itemsText, o.totalAmount, o.courierName, o.status);
        shopDao.saveOrder(model);
    }
}
