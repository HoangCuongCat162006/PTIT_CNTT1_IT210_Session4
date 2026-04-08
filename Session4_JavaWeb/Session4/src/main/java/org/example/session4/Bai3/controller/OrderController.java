package org.example.session4.Bai3.controller;

import org.example.session4.Bai3.service.OrderServiceBai3;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class OrderController {

    private final OrderServiceBai3 orderServiceBai3;

    @Autowired
    public OrderController(OrderServiceBai3 orderServiceBai3) {
        this.orderServiceBai3 = orderServiceBai3;
    }

    @GetMapping("/bai3/orders/{id}")
    @ResponseBody
    public String getOrderDetail(@PathVariable("id") Long id) {
        return orderServiceBai3.getOrderDetail(id);
    }
}