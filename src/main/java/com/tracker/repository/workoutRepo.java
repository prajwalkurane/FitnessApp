package com.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tracker.model.Workout;

public interface workoutRepo extends JpaRepository<Workout, Integer>
{

}
