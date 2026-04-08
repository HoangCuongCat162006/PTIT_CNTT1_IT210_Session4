package org.example.session4.Bai1.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    public String getAllOrders() {
        return "Danh sach toan bo don hang";
    }

    public String getOrderById(Long id) {
        return "Thong tin don hang voi ID: " + id;
    }

    public String addOrder(String name) {
        return "Da them don hang moi: " + name;
    }
}