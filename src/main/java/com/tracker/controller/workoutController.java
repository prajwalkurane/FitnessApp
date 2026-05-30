package com.tracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.tracker.model.Workout;
import com.tracker.repository.workoutRepo;

@Controller
public class workoutController 
{
	@Autowired
workoutRepo workoutrepo;
	

@GetMapping("/workout")
public String workoutPage(Model model){

List<Workout> list = workoutrepo.findAll();
model.addAttribute("workouts", list);

return "workout.jsp";

}

@PostMapping("/saveWorkout")
public String saveWorkout(@ModelAttribute Workout workout){

	workoutrepo.save(workout);

return "redirect:/workout";
}
}
