package com.tka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tka.entity.User;
import com.tka.service.UserService;

@Controller
public class UserController {
	
	@Autowired
    private UserService service;
	
	@RequestMapping("/register-page")
	public String openRegisterpage(){
		return "register";
	}
	
	@RequestMapping("/")
	public String openableWelcomePage(){
		return "login";
	}
	
	@RequestMapping("/login")
	public String userlogin(@RequestParam String username, @RequestParam String password, Model model) {
		
		User dbUser = service.loginUser(username,password);
		if(dbUser!=null) {
			return "home";
		}
		else {
			model.addAttribute("message","Invalid Credentials");
			return "login";
		}
	}
	
	@RequestMapping("/register")
	public String registerUser(@ModelAttribute User user, Model model) {
		boolean isRegister = service.registerUser(user);
		if(isRegister) {
			model.addAttribute("message","User added successfully");
			return "login";
		}else {
			model.addAttribute("message"," Somthing went Wrong");
			return "login";
		}
	}
}
