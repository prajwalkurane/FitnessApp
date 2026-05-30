package com.tracker.service;

import org.springframework.stereotype.Service;

@Service
public class planService 
{
	public String suggestPlan(int age,double weight,String goal){

	if(goal.equals("Weight Loss")){
	return "Cardio + Running + Yoga";
	}

	if(goal.equals("Weight Gain")){
	return "Weight Lifting + Strength Training";
	}

	return "General Fitness Workout";

	}

}
