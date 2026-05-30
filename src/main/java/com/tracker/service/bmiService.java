package com.tracker.service;

import org.springframework.stereotype.Service;

@Service
public class bmiService 
{
public double calculateBMI(double weight,double height) {
	height = height/100;
	return weight/(height*height);
}

public String category(double bmi) {
	if(bmi<18.5) {
		return "Underweight";
	}
	else if(bmi<25){
		return "Normal";
	}
	else if(bmi<30){
		return "Overweight";
	}

		else{
		return "Obese";
	}

	}
}

