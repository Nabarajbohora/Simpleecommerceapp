package com.example.Simpleecommerceapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Simpleecommerceapp.entity.Order;
import com.example.Simpleecommerceapp.entity.User;
import com.example.Simpleecommerceapp.repo.OrderRepo;

@Service
public class OrderService {
	@Autowired
	private  OrderRepo orderRepo;
	
	
	public List<Order> getAllOrder(){
	    	return   orderRepo.findAll();
	    	
	     }
	     public Order getAdminById(long id) {
	    	return   orderRepo.findById(id ).orElseThrow(()->new RuntimeException("User with id"+id+"Not found"));
	     }
	     
	     
	     public void createOrder(Order order) {
	    	 orderRepo.save(order);
	    	 
	    	 
	     }
	     public void updateAdmin(Order Order) {
	    	 
	    	 orderRepo.findById(Order.getId()).orElseThrow(()->new RuntimeException("User with id"+Order.getId()+"Not found"));
	    	 orderRepo.save(Order);
	    	 
	     }
	     public void deleteUser (long id) {
	    	 orderRepo.findById(id).orElseThrow(()->new RuntimeException("user with id"+id+"Not found"));
	    	 orderRepo.deleteById(id);
	    	 
	     }
	     public List<Order>findOrdersByUser(User user){
	    	 return orderRepo.findByUser(user);
	    	 
	     }
		
			
		 }
	   



