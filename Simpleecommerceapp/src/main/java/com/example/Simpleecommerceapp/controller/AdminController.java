package com.example.Simpleecommerceapp.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Simpleecommerceapp.entity.Admin;
import com.example.Simpleecommerceapp.entity.Order;
import com.example.Simpleecommerceapp.entity.Product;
import com.example.Simpleecommerceapp.entity.User;
import com.example.Simpleecommerceapp.service.AdminService;
import com.example.Simpleecommerceapp.service.OrderService;
import com.example.Simpleecommerceapp.service.ProductService;
import com.example.Simpleecommerceapp.service.UserServices;

@Controller
@RequestMapping("/admin")
public class AdminController {

	@Autowired
	private AdminService adminService;

	@Autowired
	private UserServices userService;

	@Autowired
	private OrderService orderService;

	@Autowired
	private ProductService productService;

	private User user;  // Note: consider using session or security context instead of field injection

		@GetMapping("admin/verify/credentials")
		public String verifyCredentials(@ModelAttribute("admin") Admin admin, Model model) {
			if(adminService.verifyCredentials(admin.getEmail(),admin.getPassword())) {
				return "redirect:/admin/home";
			}
			model.addAttribute("error","Envalid email or password");
			return "loginPage";
	}

	// Admin homepage
	@GetMapping("/admin/home")
	public String adminHomePage( Model model) {
        model.addAttribute("adminList", adminService.getAllAdmins());
		model.addAttribute("userList", userService.getAllUser());
        model.addAttribute("orderList", orderService.getAllOrder());
		model.addAttribute("productList", productService.getAllProduct());
		return "AdminHomepage";
	}

	// Create new admin
	@PostMapping("/add")
	public String createAdmin(@ModelAttribute Admin admin) {
		adminService.createUser(admin);
		return "redirect:/admin/home";
	}

	// Update admin by id
	@GetMapping("/update/{id}")
	public String showUpdateAdminForm(@PathVariable long id, Model model) {
		model.addAttribute("admin", adminService.getAdminById(id));
		return "updateUser";
	}

	@PostMapping("/update")
	public String updateAdmin(@ModelAttribute Admin admin) {
		adminService.updateAdmin(admin);
		return "redirect:/admin/home";
	}

	// Delete admin by id
	@GetMapping("/delete/{id}")
	public String deleteAdmin(@PathVariable long id) {
		adminService.deleteAdmin(id);
		return "redirect:/admin/home";
	}
	@GetMapping("/user/login")
	public String showLoginPage(Model model) {
		model.addAttribute("user", new User());
		return "loginPage"; // ensure templates/loginPage.html exists
	}
	// USER LOGIN (mapped to /admin/login for clarity)
	@PostMapping("/user/login")
	public String loginUser(User user,Model model) {
		if (userService.verifyCredentials(user.getEmail(),user.getPassword())) {
			user = userService.findUserByEmail(user.getEmail());
			model.addAttribute("orderList",orderService.findOrdersByUser(user));
			return "ProductPage";
		}
model.addAttribute("errror","Envalid username or password");
		return "LoginPage";
	}



	// Product Search
	@GetMapping("/product/search")
	public String productSearch(@RequestParam("name") String name, Model model) {
		Product product = (Product) productService.findProductByName(name);
		if (product != null) {
			model.addAttribute("orderList", orderService.findOrdersByUser(user));
			model.addAttribute("product", product);
			return "productPage";
		}
		model.addAttribute("error", "Sorry, product was not found...");
		model.addAttribute("orderList", orderService.findOrdersByUser(user));
		return "productPage";
	}

	// Place an order
	@PostMapping("/placeOrder")
	public String placeOrder(@ModelAttribute Order order, Model model) {
		if (user == null) {
			model.addAttribute("error", "You must be logged in to place an order.");
			return "login";
		}

		double totalAmount = order.getPrice() * order.getQuantity();
		order.setAmount(totalAmount);
		order.setUser(user);
		order.setDate(new Date());

		orderService.createOrder(order);

		model.addAttribute("amount", totalAmount);
		return "orderStatus";
	}
}
