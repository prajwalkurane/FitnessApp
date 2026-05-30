package com.tracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.tracker.service.bmiService;

@Controller
public class bmiController 
{
	@Autowired
	bmiService bmiService;

	@GetMapping("/bmi")
	public String bmiPage(){

	return "bmi.jsp";

	}

	@PostMapping("/calculateBMI")
	public String calculateBMI(@RequestParam double height,
	@RequestParam double weight,
	Model model){

	double bmi = bmiService.calculateBMI(weight,height);

	String category = bmiService.category(bmi);

	model.addAttribute("bmi",bmi);
	model.addAttribute("category",category);

	return "bmi.jsp";

	}
}
