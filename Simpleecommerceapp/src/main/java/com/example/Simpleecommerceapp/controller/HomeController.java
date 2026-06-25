package com.example.Simpleecommerceapp.controller;

import com.example.Simpleecommerceapp.entity.Admin;
import com.example.Simpleecommerceapp.entity.Message;
import com.example.Simpleecommerceapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller



public class HomeController {
	@Autowired
	private ProductService productService;

	@GetMapping({"", "/", "/home"})
	public String homePage(Model model) {
		return "homePage";
	}
	@GetMapping("/products")
	public String productPage(Model model) {
		model.addAttribute("products", productService.getAllProduct());
		return "Products";  // Must match 'Products.html'
	}

	@GetMapping("/contactUs")
	public String contactUsPage(Model model) {
		model.addAttribute("message",new Message());
		return "ContactUs"; // This should match your ContactUs.html filename
	}
	@PostMapping("/send/message")
	public String sendMessage(@ModelAttribute Message message, Model model) {
		// You can save to DB, send an email, or just log for now
		System.out.println("Message received: " + message);

		// Send a success message back to the form
		model.addAttribute("confirmation", "Thank you! Your message has been sent successfully.");
		model.addAttribute("message", new Message()); // reset form

		return "ContactUs"; // reload the same page
	}


	@GetMapping("/aboutUs")
	public String aboutUs() {

		return "AboutUs";
	}

	@GetMapping("/login")
	public String login(Model model) {
		model.addAttribute("admin", new Admin());
		return "Login";
	}
	@PostMapping("/admin/verify/credentials")
	public String verifyAdmin(@ModelAttribute Admin admin, Model model) {
		if ("admin".equals(admin.getName()) && "password".equals(admin.getPassword())) {
			return "/AdminHomePage";
		} else {
			model.addAttribute("error", "Invalid username or password");
			return "Login";
		}
}
}