package com.example.Simpleecommerceapp.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Simpleecommerceapp.entity.Order;
import com.example.Simpleecommerceapp.entity.User;

@Repository

public interface OrderRepo extends JpaRepository<Order, Long> {
    List<Order> findByUser(User user);

}