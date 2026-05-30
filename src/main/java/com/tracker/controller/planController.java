package com.tracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tracker.service.planService;

@Controller
public class planController {

	@Autowired
	planService planservice;

	@GetMapping("/plan")
	public String planPage(){

	return "plan.jsp";

	}

	@PostMapping("/suggestPlan")
	public String suggestPlan(@RequestParam int age,
	@RequestParam double weight,
	@RequestParam String goal,
	Model model){

	String plan = planservice.suggestPlan(age,weight,goal);

	model.addAttribute("plan",plan);

	return "plan.jsp";

	}
}
