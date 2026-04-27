package com.example.it210_session15_bai4.controller;

import com.example.it210_session15_bai4.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @PostMapping("/discount")
    public String applyDiscount(
            @RequestParam String category,
            @RequestParam double discount
    ) {
        int updated = productService.applyDiscount(category, discount);
        return "Đã cập nhật " + updated + " sản phẩm";
    }
}