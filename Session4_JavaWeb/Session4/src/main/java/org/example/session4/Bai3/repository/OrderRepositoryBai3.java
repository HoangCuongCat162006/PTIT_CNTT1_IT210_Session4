package org.example.session4.Bai3.repository;

import org.springframework.stereotype.Repository;

@Repository
public class OrderRepositoryBai3 {

    public String getOrderDetail(Long id) {
        return "Chi tiet don hang so " + id;
    }
}