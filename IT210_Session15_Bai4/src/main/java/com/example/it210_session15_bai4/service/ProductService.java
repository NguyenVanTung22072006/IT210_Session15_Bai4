package com.example.it210_session15_bai4.service;

import com.example.it210_session15_bai4.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    public int applyDiscount(String category, double discount) {
        if (discount <= 0 || discount > 100) {
            throw new InvalidDiscountException(
                    "Phần trăm giảm giá phải > 0 và <= 100"
            );
        }
        int updatedRows = productRepository.bulkUpdatePrice(category, discount);
        if (updatedRows == 0) {
            throw new RuntimeException(
                    "Không tìm thấy sản phẩm nào để cập nhật"
            );
        }
        return updatedRows;
    }
}