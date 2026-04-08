package org.example.session4.Bai3.service;

import org.example.session4.Bai3.repository.OrderRepositoryBai3;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceBai3 {

    private final OrderRepositoryBai3 orderRepositoryBai3;

    @Autowired
    public OrderServiceBai3(OrderRepositoryBai3 orderRepositoryBai3) {
        this.orderRepositoryBai3 = orderRepositoryBai3;
    }

    public String getOrderDetail(Long id) {
        return orderRepositoryBai3.getOrderDetail(id);
    }
}