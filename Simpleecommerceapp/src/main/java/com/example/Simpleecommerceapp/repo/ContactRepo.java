package com.example.Simpleecommerceapp.repo;

import com.example.Simpleecommerceapp.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepo extends JpaRepository<Message,Long> {
}
