package com.example.Simpleecommerceapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Simpleecommerceapp.entity.User;
import com.example.Simpleecommerceapp.service.UserServices;

@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserServices userServer;
	
	
	@GetMapping("/add/user")
	public String  addUser() {
		return "AddUser";
		
	}
	@PostMapping("/add/user")
public String addUser(User user) {
		userServer.createUser(user);
		return "Login";
	}
	@GetMapping("/update/user/{id}")
	public String updateUser(@PathVariable long id, Model model) {
		model.addAttribute("user", userServer.getUserById(id));
		
		return "updateUser";
		
	}
	@PostMapping("/update/user")	
	public String updateAdmin(User user) {
		userServer.createUser(user);
		
		return "/admin/Home";
		
	}
	@DeleteMapping("/delete/user/{id}")
	public String deleteUser(@PathVariable long id) {
		userServer.deleteUser(id);
		return "/admin/Home";
		
	}
	
	
	
	
}
