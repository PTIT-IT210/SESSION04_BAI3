package com.restaurant.bai3.repository;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {
    public String getAllOrders() {
        return "Danh sach toan bo don hang";
    }

    public String getOrderById(Long id) {
        return "Chi tiết đơn hàng số " + id;
    }



}