package org.example.session4.Bai5.controller;

import org.example.session4.Bai5.service.OrderManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@ResponseBody
@RequestMapping("/bai5/orders")
public class OrderManagementController {

    private final OrderManagementService orderManagementService;

    @Autowired
    public OrderManagementController(OrderManagementService orderManagementService) {
        this.orderManagementService = orderManagementService;
    }

    @GetMapping("/{id}")
    public String getOrderById(@PathVariable("id") String id) {
        try {
            Long orderId = Long.parseLong(id);
            return orderManagementService.getOrderById(orderId);
        } catch (NumberFormatException e) {
            return "ID don hang phai la mot so";
        }
    }

    @PostMapping
    public String createOrder(@RequestParam("customerName") String customerName) {
        return orderManagementService.createOrder(customerName);
    }

    @DeleteMapping("/{id}")
    public String cancelOrder(@PathVariable("id") String id) {
        try {
            Long orderId = Long.parseLong(id);
            return orderManagementService.cancelOrder(orderId);
        } catch (NumberFormatException e) {
            return "ID don hang phai la mot so";
        }
    }
}