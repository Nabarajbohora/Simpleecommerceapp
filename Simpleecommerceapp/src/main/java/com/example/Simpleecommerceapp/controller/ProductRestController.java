package com.example.Simpleecommerceapp.controller;

import com.example.Simpleecommerceapp.entity.Product;
import com.example.Simpleecommerceapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductRestController {

    @Autowired
    private ProductService productService;

    // ✅ Get products by vendor name
    @GetMapping("/vendor/{vendorName}")
    public List<Product> getProductsByVendor(@PathVariable String vendorName) {
        return productService.getProductsByVendorName(vendorName);
    }

    // ✅ Get products by product name
    @GetMapping("/name/{name}")
    public List<Product> getProductsByName(@PathVariable String name) {
        return productService.getProductsByName(name);
    }
}
