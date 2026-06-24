package com.example.product_management.controller;

import com.example.product_management.model.Product;
import com.example.product_management.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController // Định nghĩa Rest API, tự động chuyển đổi dữ liệu trả về thành chuỗi JSON
@RequestMapping("/api/v1/products") // Định tuyến URL endpoint cơ sở cho danh sách sản phẩm
public class ProductController {

    private final ProductService productService;

    // Sử dụng Constructor Injection (khuyến nghị thay cho @Autowired trên field)
    // để Tiêm (Inject) ProductService từ Spring Container vào Controller này.
    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Đón nhận phương thức HTTP GET thông qua URL: http://localhost:8080/api/v1/products
    @GetMapping
    public List<Product> viewAllProducts() {
        // Gọi xuống Service để lấy danh sách từ bộ nhớ RAM
        return productService.getAllProducts();
    }
}