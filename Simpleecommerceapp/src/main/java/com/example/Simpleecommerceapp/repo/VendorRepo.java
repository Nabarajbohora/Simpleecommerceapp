package com.example.Simpleecommerceapp.repo;

import com.example.Simpleecommerceapp.entity.Vendor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendorRepo extends JpaRepository<Vendor, Long> {
    Vendor findByName(String name);
}
