package org.example.session4.Bai2.repository;

import org.springframework.stereotype.Repository;

@Repository
public class MenuRepository {

    public String getMenuByCategory(String category) {
        return "Thuc don thuoc loai: " + category;
    }
}