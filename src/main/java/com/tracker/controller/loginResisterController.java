package com.tracker.controller;

import javax.servlet.http.HttpSession;
import javax.websocket.Session;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.tracker.model.User;

import com.tracker.service.userService;

@Controller
public class loginResisterController 
{
	@Autowired
	userService service;
	
	@GetMapping("/")
	public String loginPage() {
		return "login.jsp";
	}
	
	@PostMapping("/login")
	public String login(@RequestParam String email,@RequestParam String password,Model model,HttpSession session) {
		
		User user = service.login(email, password); 
		
		if(user!=null)
	{	
			session.setAttribute("loggedUser", user);
			//model.addAttribute("user",user);
			return "dashboard.jsp";
	}
	model.addAttribute("error","Invalid Login");
		return "login.jsp";
}
	
	@GetMapping("/login")
	public String login() {
	    return "login.jsp";
	}
	

	@GetMapping("/register")
	public String registerPage() {
	    return "register.jsp";
	}  
	
	@PostMapping("/register")
	public String registerpage(@ModelAttribute User user) 
	    {
		  service.register(user);
	        return "login.jsp";
	    }
}
