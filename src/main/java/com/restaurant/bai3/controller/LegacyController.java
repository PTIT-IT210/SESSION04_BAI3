package com.restaurant.bai3.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.restaurant.bai3.service.OrderService;

@Controller("legacyControllerBai3")
public class LegacyController {
    private OrderService orderService;

    @Autowired
    public LegacyController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping(value = "/bai3/orders")
    @ResponseBody
    public String getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping(value = "/bai3/orders/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

//    Phần 1A: Vị trí của số 5 trong URL
//    Cách A: /bai3/orders/5 + @PathVariable
//
//    Số 5 nằm trong phần đường dẫn (Path segment) của URL
//    Cụ thể: http://localhost:8080/bai3/orders/5
//    Nó được coi là một phần không thể tách rời của URL, định danh tài nguyên cụ thể
//    Cách B: /bai3/orders?id=5 + @RequestParam
//
//    Số 5 nằm trong chuỗi truy vấn (Query String) của URL
//    Cụ thể: http://localhost:8080/bai3/orders?id=5
//    Nó được truyền dưới dạng tham số, có thể tùy chọn
//    Phần 1B: Cách tiếp cận phù hợp hơn
//    Lựa chọn: Cách A - @PathVariable
//
//    Lý do:
//
//    Tuân theo REST API Best Practice: Khi cần lấy chi tiết của một đối tượng cụ thể (resource), ID nên được đặt trong URL Path, không phải Query String
//    Ngữ nghĩa rõ ràng: /bai3/orders/5 rõ ràng biểu thị "đơn hàng số 5" (một tài nguyên cụ thể), không phải là một tham số tùy chọn
//    Chuẩn mực Industry: @PathVariable dùng cho tham số bắt buộc và resource identifier, @RequestParam dùng cho tham số tùy chọn hoặc filtering
//    Caching dễ dàng: URL path-based dễ được HTTP cache hơn query string


    @GetMapping(value = "/bai3/menu")
    @ResponseBody
    public String getMenu(@RequestParam(required = false, defaultValue = "chay") String category) {
        return "Thực đơn loại: " + category;
    }

}