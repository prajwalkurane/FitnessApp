package com.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tracker.model.Goal;

public interface goalRepo extends JpaRepository<Goal, Integer> 
{

}
