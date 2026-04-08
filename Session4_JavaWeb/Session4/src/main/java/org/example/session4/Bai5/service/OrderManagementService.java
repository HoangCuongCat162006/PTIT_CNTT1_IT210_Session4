package org.example.session4.Bai5.service;

import org.example.session4.Bai5.repository.OrderManagementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderManagementService {

    private final OrderManagementRepository orderManagementRepository;

    @Autowired
    public OrderManagementService(OrderManagementRepository orderManagementRepository) {
        this.orderManagementRepository = orderManagementRepository;
    }

    public String getOrderById(Long id) {
        return orderManagementRepository.getOrderById(id);
    }

    public String createOrder(String customerName) {
        return orderManagementRepository.createOrder(customerName);
    }

    public String cancelOrder(Long id) {
        return orderManagementRepository.cancelOrder(id);
    }
}