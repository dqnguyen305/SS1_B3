package com.example.product_management.service;

import com.example.product_management.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service // Đánh dấu để Spring Container tự động nhận diện và quản lý dưới dạng một Bean
public class ProductService {

    // Tạo một List để chứa sẵn dữ liệu sản phẩm giả lập trên RAM
    private final List<Product> productList = new ArrayList<>();

    // Khối Block Instance để tự động nạp sẵn 3 sản phẩm khi Bean Service được tạo
    public ProductService() {
        productList.add(new Product(1L, "Sách Lập Trình Java Spring Boot", 150000.0));
        productList.add(new Product(2L, "Giáo Trình Tối Ưu Cơ Sở Dữ Liệu", 185000.0));
        productList.add(new Product(3L, "Tai Nghe Không Dây Bluetooth", 350000.0));
    }

    // Hàm trả về toàn bộ danh sách sản phẩm
    public List<Product> getAllProducts() {
        return productList;
    }
}