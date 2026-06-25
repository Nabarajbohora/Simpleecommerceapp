package com.example.Simpleecommerceapp.repo;

import com.example.Simpleecommerceapp.entity.Product;
import com.example.Simpleecommerceapp.entity.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    List<Product> findByVendor(Vendor vendor);

    List<Product> findByVendorId(Long vendorId);

    List<Product> findByVendor_Name(String vendorName);

    List<Product> findByName(String name);
}
