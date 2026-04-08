package org.example.session4.Bai5.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderManagementRepository {

    public String getOrderById(Long id) {
        return "Thong tin don hang co ID: " + id;
    }

    public String createOrder(String customerName) {
        return "Da tao don hang moi cho khach hang: " + customerName;
    }

    public String cancelOrder(Long id) {
        return "Da huy don hang co ID: " + id;
    }
}