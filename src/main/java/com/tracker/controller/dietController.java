package com.tracker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class dietController 
{
	@GetMapping("/diet")
public String dietPage() {
	return "diet.jsp";
}
	@PostMapping("/getDiet")
	public String getDiet(@RequestParam String goal, Model model){

	String diet="";

	if(goal.equals("Weight Loss")){

	diet="Breakfast: Oats<br>Lunch: Brown Rice + Veggies<br>Dinner: Soup";

	}

	else if(goal.equals("Weight Gain")){

	diet="Breakfast: Eggs + Milk<br>Lunch: Chicken + Rice<br>Dinner: Paneer + Roti";

	}

	else{

	diet="Balanced Diet with Fruits and Protein";

	}

	model.addAttribute("diet",diet);

	return "diet.jsp";
	}
}
